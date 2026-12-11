package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0630m;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class I extends AbstractC1220c {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, I> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected I0 unknownFields;

    public I() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = I0.f8276f;
    }

    public static G access$000(AbstractC1255u abstractC1255u) {
        abstractC1255u.getClass();
        return (G) abstractC1255u;
    }

    public static void b(I i5) {
        if (i5 == null || i5.isInitialized()) {
            return;
        }
        H0 newUninitializedMessageException = i5.newUninitializedMessageException();
        newUninitializedMessageException.getClass();
        throw new X(newUninitializedMessageException.getMessage());
    }

    public static I c(I i5, InputStream inputStream, C1259w c1259w) {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            AbstractC1244o g2 = AbstractC1244o.g(new C1216a(inputStream, AbstractC1244o.s(inputStream, read)));
            I parsePartialFrom = parsePartialFrom(i5, g2, c1259w);
            g2.a(0);
            return parsePartialFrom;
        } catch (X e6) {
            if (e6.f8302S) {
                throw new X(e6.getMessage(), e6);
            }
            throw e6;
        } catch (IOException e7) {
            throw new X(e7.getMessage(), e7);
        }
    }

    public static I d(I i5, byte[] bArr, int i6, int i7, C1259w c1259w) {
        I newMutableInstance = i5.newMutableInstance();
        try {
            A0 b2 = C1262x0.f8423c.b(newMutableInstance);
            b2.h(newMutableInstance, bArr, i6, i6 + i7, new com.google.android.gms.internal.measurement.P(c1259w));
            b2.b(newMutableInstance);
            return newMutableInstance;
        } catch (H0 e6) {
            throw new X(e6.getMessage());
        } catch (X e7) {
            if (e7.f8302S) {
                throw new X(e7.getMessage(), e7);
            }
            throw e7;
        } catch (IOException e8) {
            if (e8.getCause() instanceof X) {
                throw ((X) e8.getCause());
            }
            throw new X(e8.getMessage(), e8);
        } catch (IndexOutOfBoundsException unused) {
            throw X.g();
        }
    }

    public static K emptyBooleanList() {
        return C1226f.f8342V;
    }

    public static L emptyDoubleList() {
        return C1253t.f8415V;
    }

    public static P emptyFloatList() {
        return B.f8244V;
    }

    public static Q emptyIntList() {
        return J.f8282V;
    }

    public static T emptyLongList() {
        return C1225e0.f8339V;
    }

    public static <E> U emptyProtobufList() {
        return C1264y0.f8428V;
    }

    public static <T extends I> T getDefaultInstance(Class<T> cls) {
        T t3 = (T) defaultInstanceMap.get(cls);
        if (t3 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t3 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e6) {
                throw new IllegalStateException("Class initialization cannot fail.", e6);
            }
        }
        if (t3 != null) {
            return t3;
        }
        T t6 = (T) ((I) R0.b(cls)).getDefaultInstanceForType();
        if (t6 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t6);
        return t6;
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e6);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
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

    public static Q mutableCopy(Q q2) {
        J j = (J) q2;
        int i5 = j.f8284U;
        int i6 = i5 == 0 ? 10 : i5 * 2;
        if (i6 >= i5) {
            return new J(Arrays.copyOf(j.f8283T, i6), j.f8284U, true);
        }
        throw new IllegalArgumentException();
    }

    public static Object newMessageInfo(InterfaceC1245o0 interfaceC1245o0, String str, Object[] objArr) {
        return new C1266z0(interfaceC1245o0, str, objArr);
    }

    public static <ContainingType extends InterfaceC1245o0, Type> G newRepeatedGeneratedExtension(ContainingType containingtype, InterfaceC1245o0 interfaceC1245o0, N n4, int i5, Z0 z02, boolean z2, Class cls) {
        return new G(containingtype, Collections.EMPTY_LIST, interfaceC1245o0, new F(n4, i5, z02, true, z2));
    }

    public static <ContainingType extends InterfaceC1245o0, Type> G newSingularGeneratedExtension(ContainingType containingtype, Type type, InterfaceC1245o0 interfaceC1245o0, N n4, int i5, Z0 z02, Class cls) {
        return new G(containingtype, type, interfaceC1245o0, new F(n4, i5, z02, false, false));
    }

    public static <T extends I> T parseDelimitedFrom(T t3, InputStream inputStream) {
        T t6 = (T) c(t3, inputStream, C1259w.a());
        b(t6);
        return t6;
    }

    public static <T extends I> T parseFrom(T t3, ByteBuffer byteBuffer, C1259w c1259w) {
        AbstractC1244o f6;
        if (byteBuffer.hasArray()) {
            f6 = AbstractC1244o.f(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && R0.f8293d) {
            f6 = new C1242n(byteBuffer, false);
        } else {
            int remaining = byteBuffer.remaining();
            byte[] bArr = new byte[remaining];
            byteBuffer.duplicate().get(bArr);
            f6 = AbstractC1244o.f(bArr, 0, remaining, true);
        }
        T t6 = (T) parseFrom(t3, f6, c1259w);
        b(t6);
        return t6;
    }

    public static <T extends I> T parsePartialFrom(T t3, AbstractC1244o abstractC1244o, C1259w c1259w) {
        T t6 = (T) t3.newMutableInstance();
        try {
            A0 b2 = C1262x0.f8423c.b(t6);
            C0630m c0630m = abstractC1244o.f8386b;
            if (c0630m == null) {
                c0630m = new C0630m(abstractC1244o);
            }
            b2.j(t6, c0630m, c1259w);
            b2.b(t6);
            return t6;
        } catch (H0 e6) {
            throw new X(e6.getMessage());
        } catch (X e7) {
            if (e7.f8302S) {
                throw new X(e7.getMessage(), e7);
            }
            throw e7;
        } catch (IOException e8) {
            if (e8.getCause() instanceof X) {
                throw ((X) e8.getCause());
            }
            throw new X(e8.getMessage(), e8);
        } catch (RuntimeException e9) {
            if (e9.getCause() instanceof X) {
                throw ((X) e9.getCause());
            }
            throw e9;
        }
    }

    public static <T extends I> void registerDefaultInstance(Class<T> cls, T t3) {
        t3.markImmutable();
        defaultInstanceMap.put(cls, t3);
    }

    public Object buildMessageInfo() {
        return dynamicMethod(H.f8270U);
    }

    public void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    public void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    public int computeHashCode() {
        C1262x0 c1262x0 = C1262x0.f8423c;
        c1262x0.getClass();
        return c1262x0.a(getClass()).i(this);
    }

    public final <MessageType extends I, BuilderType extends D> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(H.f8272W);
    }

    public Object dynamicMethod(H h6, Object obj) {
        return dynamicMethod(h6, obj, null);
    }

    public abstract Object dynamicMethod(H h6, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1262x0 c1262x0 = C1262x0.f8423c;
        c1262x0.getClass();
        return c1262x0.a(getClass()).g(this, (I) obj);
    }

    public int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public final InterfaceC1258v0 getParserForType() {
        return (InterfaceC1258v0) dynamicMethod(H.f8274Y);
    }

    @Override // com.google.protobuf.AbstractC1220c
    public int getSerializedSize(A0 a02) {
        int e6;
        int e7;
        if (isMutable()) {
            if (a02 == null) {
                C1262x0 c1262x0 = C1262x0.f8423c;
                c1262x0.getClass();
                e7 = c1262x0.a(getClass()).e(this);
            } else {
                e7 = a02.e(this);
            }
            if (e7 >= 0) {
                return e7;
            }
            throw new IllegalStateException(android.support.v4.media.session.a.l(e7, "serialized size must be non-negative, was "));
        }
        if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
            return getMemoizedSerializedSize();
        }
        if (a02 == null) {
            C1262x0 c1262x02 = C1262x0.f8423c;
            c1262x02.getClass();
            e6 = c1262x02.a(getClass()).e(this);
        } else {
            e6 = a02.e(this);
        }
        setMemoizedSerializedSize(e6);
        return e6;
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    public boolean hashCodeIsNotMemoized() {
        return getMemoizedHashCode() == 0;
    }

    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public boolean isMutable() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public void makeImmutable() {
        C1262x0 c1262x0 = C1262x0.f8423c;
        c1262x0.getClass();
        c1262x0.a(getClass()).b(this);
        markImmutable();
    }

    public void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public void mergeLengthDelimitedField(int i5, AbstractC1236k abstractC1236k) {
        if (this.unknownFields == I0.f8276f) {
            this.unknownFields = new I0();
        }
        I0 i02 = this.unknownFields;
        i02.a();
        if (i5 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        i02.f((i5 << 3) | 2, abstractC1236k);
    }

    public final void mergeUnknownFields(I0 i02) {
        this.unknownFields = I0.e(this.unknownFields, i02);
    }

    public void mergeVarintField(int i5, int i6) {
        if (this.unknownFields == I0.f8276f) {
            this.unknownFields = new I0();
        }
        I0 i02 = this.unknownFields;
        i02.a();
        if (i5 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        i02.f(i5 << 3, Long.valueOf(i6));
    }

    public I newMutableInstance() {
        return (I) dynamicMethod(H.f8271V);
    }

    public boolean parseUnknownField(int i5, AbstractC1244o abstractC1244o) {
        if ((i5 & 7) == 4) {
            return false;
        }
        if (this.unknownFields == I0.f8276f) {
            this.unknownFields = new I0();
        }
        return this.unknownFields.d(i5, abstractC1244o);
    }

    public void setMemoizedHashCode(int i5) {
        this.memoizedHashCode = i5;
    }

    public void setMemoizedSerializedSize(int i5) {
        if (i5 < 0) {
            throw new IllegalStateException(android.support.v4.media.session.a.l(i5, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i5 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC1249q0.f8390a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC1249q0.c(this, sb, 0);
        return sb.toString();
    }

    @Override // com.google.protobuf.InterfaceC1245o0
    public void writeTo(AbstractC1251s abstractC1251s) {
        C1262x0 c1262x0 = C1262x0.f8423c;
        c1262x0.getClass();
        A0 a3 = c1262x0.a(getClass());
        C1229g0 c1229g0 = abstractC1251s.f8411c;
        if (c1229g0 == null) {
            c1229g0 = new C1229g0(abstractC1251s);
        }
        a3.f(this, c1229g0);
    }

    public static final <T extends I> boolean isInitialized(T t3, boolean z2) {
        byte byteValue = ((Byte) t3.dynamicMethod(H.f8268S)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C1262x0 c1262x0 = C1262x0.f8423c;
        c1262x0.getClass();
        boolean c6 = c1262x0.a(t3.getClass()).c(t3);
        if (z2) {
            t3.dynamicMethod(H.f8269T, c6 ? t3 : null);
        }
        return c6;
    }

    public final <MessageType extends I, BuilderType extends D> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((I) messagetype);
    }

    public Object dynamicMethod(H h6) {
        return dynamicMethod(h6, null, null);
    }

    @Override // com.google.protobuf.InterfaceC1247p0
    public final I getDefaultInstanceForType() {
        return (I) dynamicMethod(H.f8273X);
    }

    @Override // com.google.protobuf.InterfaceC1245o0
    public final D newBuilderForType() {
        return (D) dynamicMethod(H.f8272W);
    }

    /* renamed from: toBuilder, reason: merged with bridge method [inline-methods] */
    public final D m20toBuilder() {
        return ((D) dynamicMethod(H.f8272W)).mergeFrom(this);
    }

    public static <T extends I> T parseDelimitedFrom(T t3, InputStream inputStream, C1259w c1259w) {
        T t6 = (T) c(t3, inputStream, c1259w);
        b(t6);
        return t6;
    }

    public static T mutableCopy(T t3) {
        C1225e0 c1225e0 = (C1225e0) t3;
        int i5 = c1225e0.f8341U;
        int i6 = i5 == 0 ? 10 : i5 * 2;
        if (i6 >= i5) {
            return new C1225e0(Arrays.copyOf(c1225e0.f8340T, i6), c1225e0.f8341U, true);
        }
        throw new IllegalArgumentException();
    }

    public static P mutableCopy(P p6) {
        B b2 = (B) p6;
        int i5 = b2.f8246U;
        int i6 = i5 == 0 ? 10 : i5 * 2;
        if (i6 >= i5) {
            return new B(Arrays.copyOf(b2.f8245T, i6), b2.f8246U, true);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends I> T parseFrom(T t3, ByteBuffer byteBuffer) {
        return (T) parseFrom(t3, byteBuffer, C1259w.a());
    }

    public static L mutableCopy(L l6) {
        C1253t c1253t = (C1253t) l6;
        int i5 = c1253t.f8417U;
        int i6 = i5 == 0 ? 10 : i5 * 2;
        if (i6 >= i5) {
            return new C1253t(Arrays.copyOf(c1253t.f8416T, i6), c1253t.f8417U, true);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends I> T parseFrom(T t3, AbstractC1236k abstractC1236k) {
        T t6 = (T) parseFrom(t3, abstractC1236k, C1259w.a());
        b(t6);
        return t6;
    }

    public static <T extends I> T parseFrom(T t3, AbstractC1236k abstractC1236k, C1259w c1259w) {
        AbstractC1244o l6 = abstractC1236k.l();
        T t6 = (T) parsePartialFrom(t3, l6, c1259w);
        l6.a(0);
        b(t6);
        return t6;
    }

    public static K mutableCopy(K k6) {
        C1226f c1226f = (C1226f) k6;
        int i5 = c1226f.f8344U;
        int i6 = i5 == 0 ? 10 : i5 * 2;
        if (i6 >= i5) {
            return new C1226f(Arrays.copyOf(c1226f.f8343T, i6), c1226f.f8344U, true);
        }
        throw new IllegalArgumentException();
    }

    public static <T extends I> T parseFrom(T t3, byte[] bArr) {
        T t6 = (T) d(t3, bArr, 0, bArr.length, C1259w.a());
        b(t6);
        return t6;
    }

    public static <E> U mutableCopy(U u3) {
        int size = u3.size();
        return u3.d(size == 0 ? 10 : size * 2);
    }

    public static <T extends I> T parseFrom(T t3, byte[] bArr, C1259w c1259w) {
        T t6 = (T) d(t3, bArr, 0, bArr.length, c1259w);
        b(t6);
        return t6;
    }

    @Override // com.google.protobuf.InterfaceC1245o0
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    public static <T extends I> T parsePartialFrom(T t3, AbstractC1244o abstractC1244o) {
        return (T) parsePartialFrom(t3, abstractC1244o, C1259w.a());
    }

    public static <T extends I> T parseFrom(T t3, InputStream inputStream) {
        T t6 = (T) parsePartialFrom(t3, AbstractC1244o.g(inputStream), C1259w.a());
        b(t6);
        return t6;
    }

    public static <T extends I> T parseFrom(T t3, InputStream inputStream, C1259w c1259w) {
        T t6 = (T) parsePartialFrom(t3, AbstractC1244o.g(inputStream), c1259w);
        b(t6);
        return t6;
    }

    public static <T extends I> T parseFrom(T t3, AbstractC1244o abstractC1244o) {
        return (T) parseFrom(t3, abstractC1244o, C1259w.a());
    }

    public static <T extends I> T parseFrom(T t3, AbstractC1244o abstractC1244o, C1259w c1259w) {
        T t6 = (T) parsePartialFrom(t3, abstractC1244o, c1259w);
        b(t6);
        return t6;
    }
}
