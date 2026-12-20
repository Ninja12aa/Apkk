package p134i7;

import com.google.crypto.tink.shaded.protobuf.AbstractC2408a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.AbstractC2417j;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.S;
import com.google.crypto.tink.shaded.protobuf.a0;
import com.google.crypto.tink.shaded.protobuf.d0;
import java.io.IOException;

/* JADX INFO: compiled from: HmacKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class u extends GeneratedMessageLite<u, b> implements S {
    private static final u DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile a0<u> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private AbstractC2416i keyValue_ = AbstractC2416i.f21305b;
    private w params_;
    private int version_;

    /* JADX INFO: compiled from: HmacKey.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28773a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f28773a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28773a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28773a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28773a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28773a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28773a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f28773a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: HmacKey.java */
    public static final class b extends GeneratedMessageLite.a<u, b> implements S {
        private b() {
            super(u.DEFAULT_INSTANCE);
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
        u uVar = new u();
        DEFAULT_INSTANCE = uVar;
        GeneratedMessageLite.F(u.class, uVar);
    }

    private u() {
    }

    public static void H(u uVar, AbstractC2416i.h hVar) {
        uVar.getClass();
        uVar.keyValue_ = hVar;
    }

    public static void I(u uVar, w wVar) {
        uVar.getClass();
        uVar.params_ = wVar;
        uVar.bitField0_ |= 1;
    }

    public static u K() {
        return DEFAULT_INSTANCE;
    }

    public static b O() {
        return (b) DEFAULT_INSTANCE.r();
    }

    public static u P(C2424q c2424q, AbstractC2416i abstractC2416i) {
        return (u) GeneratedMessageLite.C(DEFAULT_INSTANCE, abstractC2416i, c2424q);
    }

    public static a0<u> R() {
        return DEFAULT_INSTANCE.i();
    }

    public final AbstractC2416i L() {
        return this.keyValue_;
    }

    public final w M() {
        w wVar = this.params_;
        return wVar == null ? w.K() : wVar;
    }

    public final int N() {
        return this.version_;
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
        switch (a.f28773a[methodToInvoke.ordinal()]) {
            case 1:
                return new u();
            case 2:
                return new b(0);
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"bitField0_", "version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<u> bVar = PARSER;
                if (bVar == null) {
                    synchronized (u.class) {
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
