package com.google.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.protobuf.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0639w extends AbstractC0613a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0639w> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected m0 unknownFields;

    public AbstractC0639w() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = m0.f11374f;
    }

    public static AbstractC0639w e(Class cls) {
        AbstractC0639w abstractC0639w = defaultInstanceMap.get(cls);
        if (abstractC0639w == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0639w = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (abstractC0639w != null) {
            return abstractC0639w;
        }
        AbstractC0639w abstractC0639w2 = (AbstractC0639w) ((AbstractC0639w) v0.b(cls)).d(6);
        if (abstractC0639w2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC0639w2);
        return abstractC0639w2;
    }

    public static Object f(Method method, AbstractC0613a abstractC0613a, Object... objArr) {
        try {
            return method.invoke(abstractC0613a, objArr);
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

    public static final boolean g(AbstractC0639w abstractC0639w, boolean z8) {
        byte byteValue = ((Byte) abstractC0639w.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C0618c0 c0618c0 = C0618c0.f11338c;
        c0618c0.getClass();
        boolean c3 = c0618c0.a(abstractC0639w.getClass()).c(abstractC0639w);
        if (z8) {
            abstractC0639w.d(2);
        }
        return c3;
    }

    public static void k(Class cls, AbstractC0639w abstractC0639w) {
        abstractC0639w.i();
        defaultInstanceMap.put(cls, abstractC0639w);
    }

    @Override // com.google.protobuf.AbstractC0613a
    public final int a(InterfaceC0622e0 interfaceC0622e0) {
        int d4;
        int d7;
        if (h()) {
            if (interfaceC0622e0 == null) {
                C0618c0 c0618c0 = C0618c0.f11338c;
                c0618c0.getClass();
                d7 = c0618c0.a(getClass()).d(this);
            } else {
                d7 = interfaceC0622e0.d(this);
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
        if (interfaceC0622e0 == null) {
            C0618c0 c0618c02 = C0618c0.f11338c;
            c0618c02.getClass();
            d4 = c0618c02.a(getClass()).d(this);
        } else {
            d4 = interfaceC0622e0.d(this);
        }
        l(d4);
        return d4;
    }

    @Override // com.google.protobuf.AbstractC0613a
    public final void c(C0627j c0627j) {
        C0618c0 c0618c0 = C0618c0.f11338c;
        c0618c0.getClass();
        InterfaceC0622e0 a2 = c0618c0.a(getClass());
        O o8 = c0627j.f11364c;
        if (o8 == null) {
            o8 = new O(c0627j);
        }
        a2.e(this, o8);
    }

    public abstract Object d(int i9);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0618c0 c0618c0 = C0618c0.f11338c;
        c0618c0.getClass();
        return c0618c0.a(getClass()).f(this, (AbstractC0639w) obj);
    }

    public final boolean h() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final int hashCode() {
        if (h()) {
            C0618c0 c0618c0 = C0618c0.f11338c;
            c0618c0.getClass();
            return c0618c0.a(getClass()).h(this);
        }
        if (this.memoizedHashCode == 0) {
            C0618c0 c0618c02 = C0618c0.f11338c;
            c0618c02.getClass();
            this.memoizedHashCode = c0618c02.a(getClass()).h(this);
        }
        return this.memoizedHashCode;
    }

    public final void i() {
        this.memoizedSerializedSize &= com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    public final AbstractC0639w j() {
        return (AbstractC0639w) d(4);
    }

    public final void l(int i9) {
        if (i9 < 0) {
            throw new IllegalStateException(h.e.i(i9, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i9 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = V.f11317a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        V.c(this, sb, 0);
        return sb.toString();
    }
}
