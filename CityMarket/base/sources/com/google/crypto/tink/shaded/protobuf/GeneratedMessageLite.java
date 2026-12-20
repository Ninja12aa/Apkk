package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2408a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Class<?>, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected m0 unknownFields = m0.f21352f;

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    public static abstract class a<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2408a.AbstractC0249a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f21195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f21196b;

        public a(MessageType messagetype) {
            this.f21195a = messagetype;
            if (messagetype.x()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f21196b = (MessageType) messagetype.B();
        }

        public static <MessageType> void u(MessageType messagetype, MessageType messagetype2) {
            b0.f21257c.b(messagetype).a(messagetype, messagetype2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a, com.google.crypto.tink.shaded.protobuf.Q.a
        public /* bridge */ /* synthetic */ Q.a Q(AbstractC2417j abstractC2417j, C2424q c2424q) throws IOException {
            s(abstractC2417j, c2424q);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.S
        public final boolean a() {
            return GeneratedMessageLite.w(this.f21196b, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.S
        public GeneratedMessageLite g() {
            return this.f21195a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a
        public AbstractC2408a.AbstractC0249a l(AbstractC2408a abstractC2408a) {
            t((GeneratedMessageLite) abstractC2408a);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ AbstractC2408a.AbstractC0249a Q(AbstractC2417j abstractC2417j, C2424q c2424q) throws IOException {
            s(abstractC2417j, c2424q);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Q.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public final MessageType b() {
            MessageType messagetype = (MessageType) B0();
            messagetype.getClass();
            if (GeneratedMessageLite.w(messagetype, true)) {
                return messagetype;
            }
            throw new k0(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Q.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public final MessageType B0() {
            if (!this.f21196b.x()) {
                return this.f21196b;
            }
            this.f21196b.y();
            return this.f21196b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final BuilderType k() {
            BuilderType buildertype = (BuilderType) this.f21195a.f();
            buildertype.f21196b = (MessageType) B0();
            return buildertype;
        }

        public final void r() {
            if (this.f21196b.x()) {
                return;
            }
            MessageType messagetype = (MessageType) this.f21195a.B();
            u(messagetype, this.f21196b);
            this.f21196b = messagetype;
        }

        public final void s(AbstractC2417j abstractC2417j, C2424q c2424q) throws IOException {
            r();
            try {
                b0.f21257c.b(this.f21196b).i(this.f21196b, C2418k.a(abstractC2417j), c2424q);
            } catch (RuntimeException e10) {
                if (!(e10.getCause() instanceof IOException)) {
                    throw e10;
                }
                throw ((IOException) e10.getCause());
            }
        }

        public final void t(GeneratedMessageLite generatedMessageLite) {
            if (this.f21195a.equals(generatedMessageLite)) {
                return;
            }
            r();
            u(this.f21196b, generatedMessageLite);
        }
    }

    public static class b<T extends GeneratedMessageLite<T, ?>> extends AbstractC2409b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f21197a;

        public b(T t10) {
            this.f21197a = t10;
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends GeneratedMessageLite<MessageType, BuilderType> implements S {
        protected C2428v<d> extensions = C2428v.f21393d;

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.Q
        public final /* bridge */ /* synthetic */ a c() {
            return c();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.Q
        public final /* bridge */ /* synthetic */ a f() {
            return f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.S
        public final /* bridge */ /* synthetic */ GeneratedMessageLite g() {
            return g();
        }
    }

    public static final class d implements C2428v.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2432z.b<?> f21198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat$FieldType f21200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f21201d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f21202e;

        public d(C2432z.b<?> bVar, int i10, WireFormat$FieldType wireFormat$FieldType, boolean z10, boolean z11) {
            this.f21198a = bVar;
            this.f21199b = i10;
            this.f21200c = wireFormat$FieldType;
            this.f21201d = z10;
            this.f21202e = z11;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f21199b - ((d) obj).f21199b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2428v.b
        public final a e(Q.a aVar, Q q10) {
            a aVar2 = (a) aVar;
            aVar2.t((GeneratedMessageLite) q10);
            return aVar2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2428v.b
        public final boolean g() {
            return this.f21201d;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2428v.b
        public final int getNumber() {
            return this.f21199b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2428v.b
        public final WireFormat$FieldType h() {
            return this.f21200c;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2428v.b
        public final WireFormat$JavaType i() {
            return this.f21200c.getJavaType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2428v.b
        public final boolean isPacked() {
            return this.f21202e;
        }
    }

    public static class e<ContainingType extends Q, Type> extends AbstractC2422o<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContainingType f21203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Type f21204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Q f21205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final d f21206d;

        public e(ContainingType containingtype, Type type, Q q10, d dVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (dVar.f21200c == WireFormat$FieldType.MESSAGE && q10 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f21203a = containingtype;
            this.f21204b = type;
            this.f21205c = q10;
            this.f21206d = dVar;
        }
    }

    public static <T extends GeneratedMessageLite<T, ?>> T C(T t10, AbstractC2416i abstractC2416i, C2424q c2424q) throws A {
        AbstractC2417j.a aVarG = abstractC2416i.g();
        T t11 = (T) E(t10, aVarG, c2424q);
        aVarG.a(0);
        o(t11);
        return t11;
    }

    public static <T extends GeneratedMessageLite<T, ?>> T D(T t10, byte[] bArr, C2424q c2424q) throws A {
        int length = bArr.length;
        if (length != 0) {
            t10 = (T) t10.B();
            try {
                e0 e0VarB = b0.f21257c.b(t10);
                e0VarB.f(t10, bArr, 0, length, new C2412e.b(c2424q));
                e0VarB.c(t10);
            } catch (A e10) {
                if (e10.f21161a) {
                    throw new A((IOException) e10);
                }
                throw e10;
            } catch (k0 e11) {
                throw new A(e11.getMessage());
            } catch (IOException e12) {
                if (e12.getCause() instanceof A) {
                    throw ((A) e12.getCause());
                }
                throw new A(e12);
            } catch (IndexOutOfBoundsException unused) {
                throw A.g();
            }
        }
        o(t10);
        return t10;
    }

    public static <T extends GeneratedMessageLite<T, ?>> T E(T t10, AbstractC2417j abstractC2417j, C2424q c2424q) throws A {
        T t11 = (T) t10.B();
        try {
            e0 e0VarB = b0.f21257c.b(t11);
            e0VarB.i(t11, C2418k.a(abstractC2417j), c2424q);
            e0VarB.c(t11);
            return t11;
        } catch (A e10) {
            if (e10.f21161a) {
                throw new A((IOException) e10);
            }
            throw e10;
        } catch (k0 e11) {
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

    public static <T extends GeneratedMessageLite<?, ?>> void F(Class<T> cls, T t10) {
        t10.z();
        defaultInstanceMap.put(cls, t10);
    }

    public static void o(GeneratedMessageLite generatedMessageLite) throws A {
        if (generatedMessageLite != null && !w(generatedMessageLite, true)) {
            throw new A(new k0(generatedMessageLite).getMessage());
        }
    }

    public static <T extends GeneratedMessageLite<?, ?>> T t(Class<T> cls) {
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
            generatedMessageLite = (T) ((GeneratedMessageLite) o0.b(cls)).g();
            if (generatedMessageLite == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put((Class<?>) cls, generatedMessageLite);
        }
        return (T) generatedMessageLite;
    }

    public static Object v(Method method, Q q10, Object... objArr) {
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

    public static final <T extends GeneratedMessageLite<T, ?>> boolean w(T t10, boolean z10) {
        byte bByteValue = ((Byte) t10.s(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        b0 b0Var = b0.f21257c;
        b0Var.getClass();
        boolean zD = b0Var.a(t10.getClass()).d(t10);
        if (z10) {
            t10.s(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zD;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final BuilderType f() {
        return (BuilderType) s(MethodToInvoke.NEW_BUILDER);
    }

    public final MessageType B() {
        return (MessageType) s(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final BuilderType c() {
        BuilderType buildertype = (BuilderType) s(MethodToInvoke.NEW_BUILDER);
        buildertype.t(this);
        return buildertype;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.S
    public final boolean a() {
        return w(this, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final int d() {
        return k(null);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2408a
    public final int e() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b0 b0Var = b0.f21257c;
        b0Var.getClass();
        return b0Var.a(getClass()).j(this, (GeneratedMessageLite) obj);
    }

    public final int hashCode() {
        if (x()) {
            b0 b0Var = b0.f21257c;
            b0Var.getClass();
            return b0Var.a(getClass()).e(this);
        }
        if (this.memoizedHashCode == 0) {
            b0 b0Var2 = b0.f21257c;
            b0Var2.getClass();
            this.memoizedHashCode = b0Var2.a(getClass()).e(this);
        }
        return this.memoizedHashCode;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final a0<MessageType> i() {
        return (a0) s(MethodToInvoke.GET_PARSER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final void j(AbstractC2419l abstractC2419l) {
        b0 b0Var = b0.f21257c;
        b0Var.getClass();
        b0Var.a(getClass()).g(this, C2420m.a(abstractC2419l));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2408a
    public final int k(e0 e0Var) {
        int iH;
        int iH2;
        if (x()) {
            if (e0Var == null) {
                b0 b0Var = b0.f21257c;
                b0Var.getClass();
                iH2 = b0Var.a(getClass()).h(this);
            } else {
                iH2 = e0Var.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            throw new IllegalStateException(Dc.a.k(iH2, "serialized size must be non-negative, was "));
        }
        if (e() != Integer.MAX_VALUE) {
            return e();
        }
        if (e0Var == null) {
            b0 b0Var2 = b0.f21257c;
            b0Var2.getClass();
            iH = b0Var2.a(getClass()).h(this);
        } else {
            iH = e0Var.h(this);
        }
        m(iH);
        return iH;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2408a
    public final void m(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(Dc.a.k(i10, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i10 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final void p() {
        this.memoizedHashCode = 0;
    }

    public final void q() {
        m(Integer.MAX_VALUE);
    }

    public final <MessageType2 extends GeneratedMessageLite<MessageType2, BuilderType2>, BuilderType2 extends a<MessageType2, BuilderType2>> BuilderType2 r() {
        return (BuilderType2) s(MethodToInvoke.NEW_BUILDER);
    }

    public abstract Object s(MethodToInvoke methodToInvoke);

    public final String toString() {
        String string = super.toString();
        char[] cArr = T.f21229a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        T.c(this, sb2, 0);
        return sb2.toString();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.S
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final MessageType g() {
        return (MessageType) s(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    public final boolean x() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void y() {
        b0 b0Var = b0.f21257c;
        b0Var.getClass();
        b0Var.a(getClass()).c(this);
        z();
    }

    public final void z() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }
}
