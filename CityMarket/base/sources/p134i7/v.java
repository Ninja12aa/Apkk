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

/* JADX INFO: compiled from: HmacKeyFormat.java */
/* JADX INFO: loaded from: classes.dex */
public final class v extends GeneratedMessageLite<v, b> implements S {
    private static final v DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile a0<v> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int bitField0_;
    private int keySize_;
    private w params_;
    private int version_;

    /* JADX INFO: compiled from: HmacKeyFormat.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28774a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f28774a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28774a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28774a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28774a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28774a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28774a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f28774a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: HmacKeyFormat.java */
    public static final class b extends GeneratedMessageLite.a<v, b> implements S {
        private b() {
            super(v.DEFAULT_INSTANCE);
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
        v vVar = new v();
        DEFAULT_INSTANCE = vVar;
        GeneratedMessageLite.F(v.class, vVar);
    }

    private v() {
    }

    public static void H(v vVar, int i10) {
        vVar.keySize_ = i10;
    }

    public static void I(v vVar, w wVar) {
        vVar.getClass();
        vVar.params_ = wVar;
        vVar.bitField0_ |= 1;
    }

    public static v K() {
        return DEFAULT_INSTANCE;
    }

    public static b O() {
        return (b) DEFAULT_INSTANCE.r();
    }

    public static v P(C2424q c2424q, AbstractC2416i abstractC2416i) {
        return (v) GeneratedMessageLite.C(DEFAULT_INSTANCE, abstractC2416i, c2424q);
    }

    public final int L() {
        return this.keySize_;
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
        switch (a.f28774a[methodToInvoke.ordinal()]) {
            case 1:
                return new v();
            case 2:
                return new b(0);
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"bitField0_", "params_", "keySize_", "version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a0<v> bVar = PARSER;
                if (bVar == null) {
                    synchronized (v.class) {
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
