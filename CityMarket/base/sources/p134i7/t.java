package p134i7;

import com.google.crypto.tink.shaded.protobuf.A;
import com.google.crypto.tink.shaded.protobuf.AbstractC2408a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.AbstractC2417j;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import com.google.crypto.tink.shaded.protobuf.C2432z;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.S;
import com.google.crypto.tink.shaded.protobuf.a0;
import com.google.crypto.tink.shaded.protobuf.d0;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: EncryptedKeyset.java */
/* JADX INFO: loaded from: classes.dex */
public final class t extends GeneratedMessageLite<t, b> implements S {
    private static final t DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile a0<t> PARSER;
    private int bitField0_;
    private AbstractC2416i encryptedKeyset_ = AbstractC2416i.f21305b;
    private z keysetInfo_;

    /* JADX INFO: compiled from: EncryptedKeyset.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28772a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f28772a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28772a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28772a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28772a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28772a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28772a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f28772a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: EncryptedKeyset.java */
    public static final class b extends GeneratedMessageLite.a<t, b> implements S {
        private b() {
            super(t.DEFAULT_INSTANCE);
        }

        public /* synthetic */ b(int i10) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.Q.a
        public final /* bridge */ /* synthetic */ GeneratedMessageLite B0() {
            return B0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a, com.google.crypto.tink.shaded.protobuf.Q.a
        public final /* bridge */ /* synthetic */ Q.a Q(AbstractC2417j abstractC2417j, C2424q c2424q) throws IOException {
            s(abstractC2417j, c2424q);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.Q.a
        public final /* bridge */ /* synthetic */ GeneratedMessageLite b() {
            return b();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a
        /* JADX INFO: renamed from: clone */
        public final /* bridge */ /* synthetic */ Object k() {
            return clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.S
        public final GeneratedMessageLite g() {
            return this.f21195a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a
        public final /* bridge */ /* synthetic */ GeneratedMessageLite.a k() {
            return clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a
        public final AbstractC2408a.AbstractC0249a l(AbstractC2408a abstractC2408a) {
            t((GeneratedMessageLite) abstractC2408a);
            return this;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.a$a] */
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a, com.google.crypto.tink.shaded.protobuf.Q.a
        public final /* bridge */ /* synthetic */ AbstractC2408a.AbstractC0249a l0(Q q10) {
            return l0(q10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractC2408a.AbstractC0249a
        /* JADX INFO: renamed from: m */
        public final /* bridge */ /* synthetic */ AbstractC2408a.AbstractC0249a Q(AbstractC2417j abstractC2417j, C2424q c2424q) throws IOException {
            s(abstractC2417j, c2424q);
            return this;
        }
    }

    static {
        t tVar = new t();
        DEFAULT_INSTANCE = tVar;
        GeneratedMessageLite.F(t.class, tVar);
    }

    private t() {
    }

    public static void H(t tVar, AbstractC2416i.h hVar) {
        tVar.getClass();
        tVar.encryptedKeyset_ = hVar;
    }

    public static void I(t tVar, z zVar) {
        tVar.getClass();
        tVar.keysetInfo_ = zVar;
        tVar.bitField0_ |= 1;
    }

    public static b L() {
        return (b) DEFAULT_INSTANCE.r();
    }

    public static t M(InputStream inputStream, C2424q c2424q) throws A {
        AbstractC2417j bVar;
        t tVar = DEFAULT_INSTANCE;
        if (inputStream == null) {
            byte[] bArr = C2432z.f21407b;
            bVar = AbstractC2417j.f(bArr, 0, bArr.length, false);
        } else {
            bVar = new AbstractC2417j.b(inputStream);
        }
        GeneratedMessageLite generatedMessageLiteE = GeneratedMessageLite.E(tVar, bVar, c2424q);
        GeneratedMessageLite.o(generatedMessageLiteE);
        return (t) generatedMessageLiteE;
    }

    public final AbstractC2416i K() {
        return this.encryptedKeyset_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.Q
    public final /* bridge */ /* synthetic */ GeneratedMessageLite.a c() {
        return c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.Q
    public final /* bridge */ /* synthetic */ GeneratedMessageLite.a f() {
        return f();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.S
    public final /* bridge */ /* synthetic */ GeneratedMessageLite g() {
        return g();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    public final Object s(GeneratedMessageLite.MethodToInvoke methodToInvoke) {
        switch (a.f28772a[methodToInvoke.ordinal()]) {
            case 1:
                return new t();
            case 2:
                return new b(0);
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003ဉ\u0000", new Object[]{"bitField0_", "encryptedKeyset_", "keysetInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<t> bVar = PARSER;
                if (bVar == null) {
                    synchronized (t.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new GeneratedMessageLite.b<>(DEFAULT_INSTANCE);
                                PARSER = bVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }
}
