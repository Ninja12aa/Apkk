package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC1439a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected n0 unknownFields = n0.f14788f;

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    public static abstract class a<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC1439a.AbstractC0187a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f14636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f14637b;

        public a(MessageType messagetype) {
            this.f14636a = messagetype;
            if (messagetype.r()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f14637b = (MessageType) messagetype.t();
        }

        public static <MessageType> void q(MessageType messagetype, MessageType messagetype2) {
            c0 c0Var = c0.f14696c;
            c0Var.getClass();
            c0Var.a(messagetype.getClass()).a(messagetype, messagetype2);
        }

        @Override // androidx.datastore.preferences.protobuf.S
        public final boolean a() {
            return GeneratedMessageLite.q(this.f14637b, false);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1439a.AbstractC0187a
        public final Object clone() {
            MessageType messagetype = this.f14636a;
            messagetype.getClass();
            a aVar = (a) messagetype.n(MethodToInvoke.NEW_BUILDER);
            aVar.f14637b = (MessageType) n();
            return aVar;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1439a.AbstractC0187a
        /* JADX INFO: renamed from: k */
        public final a clone() {
            MessageType messagetype = this.f14636a;
            messagetype.getClass();
            a aVar = (a) messagetype.n(MethodToInvoke.NEW_BUILDER);
            aVar.f14637b = (MessageType) n();
            return aVar;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1439a.AbstractC0187a
        public final a l(AbstractC1439a abstractC1439a) {
            p((GeneratedMessageLite) abstractC1439a);
            return this;
        }

        public final MessageType m() {
            MessageType messagetype = (MessageType) n();
            messagetype.getClass();
            if (GeneratedMessageLite.q(messagetype, true)) {
                return messagetype;
            }
            throw new l0(messagetype);
        }

        public final MessageType n() {
            if (!this.f14637b.r()) {
                return this.f14637b;
            }
            MessageType messagetype = this.f14637b;
            messagetype.getClass();
            c0 c0Var = c0.f14696c;
            c0Var.getClass();
            c0Var.a(messagetype.getClass()).c(messagetype);
            messagetype.s();
            return this.f14637b;
        }

        public final void o() {
            if (this.f14637b.r()) {
                return;
            }
            MessageType messagetype = (MessageType) this.f14636a.t();
            q(messagetype, this.f14637b);
            this.f14637b = messagetype;
        }

        public final void p(GeneratedMessageLite generatedMessageLite) {
            if (this.f14636a.equals(generatedMessageLite)) {
                return;
            }
            o();
            q(this.f14637b, generatedMessageLite);
        }
    }

    public static class b<T extends GeneratedMessageLite<T, ?>> extends AbstractC1440b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f14638a;

        public b(T t10) {
            this.f14638a = t10;
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends GeneratedMessageLite<MessageType, BuilderType> implements S {
        protected C1459v<d> extensions = C1459v.f14826d;

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite, androidx.datastore.preferences.protobuf.Q
        public final a c() {
            a aVar = (a) n(MethodToInvoke.NEW_BUILDER);
            aVar.p(this);
            return aVar;
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite, androidx.datastore.preferences.protobuf.Q
        public final a f() {
            return (a) n(MethodToInvoke.NEW_BUILDER);
        }

        @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite, androidx.datastore.preferences.protobuf.S
        public final GeneratedMessageLite g() {
            return (GeneratedMessageLite) n(MethodToInvoke.GET_DEFAULT_INSTANCE);
        }
    }

    public static final class d implements C1459v.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1463z.b<?> f14639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat$FieldType f14641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f14642d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f14643e;

        public d(C1463z.b<?> bVar, int i10, WireFormat$FieldType wireFormat$FieldType, boolean z10, boolean z11) {
            this.f14639a = bVar;
            this.f14640b = i10;
            this.f14641c = wireFormat$FieldType;
            this.f14642d = z10;
            this.f14643e = z11;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f14640b - ((d) obj).f14640b;
        }

        @Override // androidx.datastore.preferences.protobuf.C1459v.b
        public final boolean g() {
            return this.f14642d;
        }

        @Override // androidx.datastore.preferences.protobuf.C1459v.b
        public final int getNumber() {
            return this.f14640b;
        }

        @Override // androidx.datastore.preferences.protobuf.C1459v.b
        public final WireFormat$FieldType h() {
            return this.f14641c;
        }

        @Override // androidx.datastore.preferences.protobuf.C1459v.b
        public final WireFormat$JavaType i() {
            return this.f14641c.getJavaType();
        }

        @Override // androidx.datastore.preferences.protobuf.C1459v.b
        public final boolean isPacked() {
            return this.f14643e;
        }

        @Override // androidx.datastore.preferences.protobuf.C1459v.b
        public final a s(Q.a aVar, Q q10) {
            a aVar2 = (a) aVar;
            aVar2.p((GeneratedMessageLite) q10);
            return aVar2;
        }
    }

    public static class e<ContainingType extends Q, Type> extends AbstractC1453o<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContainingType f14644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Type f14645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Q f14646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final d f14647d;

        public e(ContainingType containingtype, Type type, Q q10, d dVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (dVar.f14641c == WireFormat$FieldType.MESSAGE && q10 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f14644a = containingtype;
            this.f14645b = type;
            this.f14646c = q10;
            this.f14647d = dVar;
        }
    }

    public static <T extends GeneratedMessageLite<?, ?>> T o(Class<T> cls) {
        GeneratedMessageLite<?, ?> generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (generatedMessageLite == null) {
            GeneratedMessageLite generatedMessageLite2 = (GeneratedMessageLite) p0.d(cls);
            generatedMessageLite2.getClass();
            generatedMessageLite = (T) generatedMessageLite2.n(MethodToInvoke.GET_DEFAULT_INSTANCE);
            if (generatedMessageLite == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, generatedMessageLite);
        }
        return (T) generatedMessageLite;
    }

    public static Object p(Method method, Q q10, Object... objArr) {
        try {
            return method.invoke(q10, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final <T extends GeneratedMessageLite<T, ?>> boolean q(T t10, boolean z10) {
        byte bByteValue = ((Byte) t10.n(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        c0 c0Var = c0.f14696c;
        c0Var.getClass();
        boolean zD = c0Var.a(t10.getClass()).d(t10);
        if (z10) {
            t10.n(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zD;
    }

    public static <T extends GeneratedMessageLite<T, ?>> T u(T t10, AbstractC1448j abstractC1448j, C1455q c1455q) throws A {
        T t11 = (T) t10.t();
        try {
            c0 c0Var = c0.f14696c;
            c0Var.getClass();
            f0 f0VarA = c0Var.a(t11.getClass());
            f0VarA.i(t11, C1449k.a(abstractC1448j), c1455q);
            f0VarA.c(t11);
            return t11;
        } catch (A e10) {
            if (e10.f14604a) {
                throw new A((IOException) e10);
            }
            throw e10;
        } catch (l0 e11) {
            throw new A(e11.getMessage());
        } catch (IOException e12) {
            if (e12.getCause() instanceof A) {
                throw ((A) e12.getCause());
            }
            throw new A(e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof A) {
                throw ((A) e13.getCause());
            }
            throw e13;
        }
    }

    public static <T extends GeneratedMessageLite<?, ?>> void v(Class<T> cls, T t10) {
        t10.s();
        defaultInstanceMap.put(cls, t10);
    }

    @Override // androidx.datastore.preferences.protobuf.S
    public final boolean a() {
        return q(this, true);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1439a
    public final int b() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public a c() {
        a aVar = (a) n(MethodToInvoke.NEW_BUILDER);
        aVar.p(this);
        return aVar;
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final int d() {
        return e(null);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1439a
    public final int e(f0 f0Var) {
        int iE;
        int iE2;
        if (r()) {
            if (f0Var == null) {
                c0 c0Var = c0.f14696c;
                c0Var.getClass();
                iE2 = c0Var.a(getClass()).e(this);
            } else {
                iE2 = f0Var.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            throw new IllegalStateException(Dc.a.k(iE2, "serialized size must be non-negative, was "));
        }
        if (b() != Integer.MAX_VALUE) {
            return b();
        }
        if (f0Var == null) {
            c0 c0Var2 = c0.f14696c;
            c0Var2.getClass();
            iE = c0Var2.a(getClass()).e(this);
        } else {
            iE = f0Var.e(this);
        }
        k(iE);
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c0 c0Var = c0.f14696c;
        c0Var.getClass();
        return c0Var.a(getClass()).h(this, (GeneratedMessageLite) obj);
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public a f() {
        return (a) n(MethodToInvoke.NEW_BUILDER);
    }

    @Override // androidx.datastore.preferences.protobuf.S
    public GeneratedMessageLite g() {
        return (GeneratedMessageLite) n(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    public final int hashCode() {
        if (r()) {
            c0 c0Var = c0.f14696c;
            c0Var.getClass();
            return c0Var.a(getClass()).f(this);
        }
        if (this.memoizedHashCode == 0) {
            c0 c0Var2 = c0.f14696c;
            c0Var2.getClass();
            this.memoizedHashCode = c0Var2.a(getClass()).f(this);
        }
        return this.memoizedHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final a0<MessageType> i() {
        return (a0) n(MethodToInvoke.GET_PARSER);
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final void j(AbstractC1450l abstractC1450l) {
        c0 c0Var = c0.f14696c;
        c0Var.getClass();
        c0Var.a(getClass()).g(this, C1451m.a(abstractC1450l));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1439a
    public final void k(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(Dc.a.k(i10, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i10 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final void l() {
        this.memoizedHashCode = 0;
    }

    public final void m() {
        k(Integer.MAX_VALUE);
    }

    public abstract Object n(MethodToInvoke methodToInvoke);

    public final boolean r() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void s() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final MessageType t() {
        return (MessageType) n(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = T.f14668a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        T.c(this, sb2, 0);
        return sb2.toString();
    }
}
