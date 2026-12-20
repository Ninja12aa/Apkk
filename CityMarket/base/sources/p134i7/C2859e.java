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

/* JADX INFO: renamed from: i7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AesCtrHmacAeadKeyFormat.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2859e extends GeneratedMessageLite<C2859e, b> implements S {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final C2859e DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile a0<C2859e> PARSER;
    private C2861g aesCtrKeyFormat_;
    private int bitField0_;
    private v hmacKeyFormat_;

    /* JADX INFO: renamed from: i7.e$a */
    /* JADX INFO: compiled from: AesCtrHmacAeadKeyFormat.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28757a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f28757a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28757a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28757a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28757a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28757a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28757a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f28757a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: i7.e$b */
    /* JADX INFO: compiled from: AesCtrHmacAeadKeyFormat.java */
    public static final class b extends GeneratedMessageLite.a<C2859e, b> implements S {
        private b() {
            super(C2859e.DEFAULT_INSTANCE);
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
        C2859e c2859e = new C2859e();
        DEFAULT_INSTANCE = c2859e;
        GeneratedMessageLite.F(C2859e.class, c2859e);
    }

    private C2859e() {
    }

    public static void H(C2859e c2859e, C2861g c2861g) {
        c2859e.getClass();
        c2859e.aesCtrKeyFormat_ = c2861g;
        c2859e.bitField0_ |= 1;
    }

    public static void I(C2859e c2859e, v vVar) {
        c2859e.getClass();
        c2859e.hmacKeyFormat_ = vVar;
        c2859e.bitField0_ |= 2;
    }

    public static b M() {
        return (b) DEFAULT_INSTANCE.r();
    }

    public static C2859e N(C2424q c2424q, AbstractC2416i abstractC2416i) {
        return (C2859e) GeneratedMessageLite.C(DEFAULT_INSTANCE, abstractC2416i, c2424q);
    }

    public final C2861g K() {
        C2861g c2861g = this.aesCtrKeyFormat_;
        return c2861g == null ? C2861g.K() : c2861g;
    }

    public final v L() {
        v vVar = this.hmacKeyFormat_;
        return vVar == null ? v.K() : vVar;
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
        switch (a.f28757a[methodToInvoke.ordinal()]) {
            case 1:
                return new C2859e();
            case 2:
                return new b(0);
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "aesCtrKeyFormat_", "hmacKeyFormat_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<C2859e> bVar = PARSER;
                if (bVar == null) {
                    synchronized (C2859e.class) {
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
