package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q3.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1607s0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C1607s0 DEFAULT_INSTANCE;
    public static final int HASH_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int TAG_SIZE_FIELD_NUMBER = 2;
    private int hash_;
    private int tagSize_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.A, q3.s0] */
    static {
        ?? a6 = new com.google.crypto.tink.shaded.protobuf.A();
        DEFAULT_INSTANCE = a6;
        com.google.crypto.tink.shaded.protobuf.A.t(C1607s0.class, a6);
    }

    public static C1605r0 B() {
        return (C1605r0) DEFAULT_INSTANCE.h();
    }

    public static void w(C1607s0 c1607s0, EnumC1590j0 enumC1590j0) {
        c1607s0.getClass();
        c1607s0.hash_ = enumC1590j0.a();
    }

    public static void x(C1607s0 c1607s0, int i6) {
        c1607s0.tagSize_ = i6;
    }

    public static C1607s0 y() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        return this.tagSize_;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (AbstractC1604q0.f12472a[enumC0897z.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.shaded.protobuf.A();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"hash_", "tagSize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (C1607s0.class) {
                        try {
                            com.google.crypto.tink.shaded.protobuf.b0 b0Var3 = PARSER;
                            b0Var = b0Var3;
                            if (b0Var3 == null) {
                                ?? obj = new Object();
                                PARSER = obj;
                                b0Var = obj;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return b0Var;
                }
                return b0Var2;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return (byte) 1;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final EnumC1590j0 z() {
        EnumC1590j0 enumC1590j0;
        int i6 = this.hash_;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 != 5) {
                                enumC1590j0 = null;
                            } else {
                                enumC1590j0 = EnumC1590j0.SHA224;
                            }
                        } else {
                            enumC1590j0 = EnumC1590j0.SHA512;
                        }
                    } else {
                        enumC1590j0 = EnumC1590j0.SHA256;
                    }
                } else {
                    enumC1590j0 = EnumC1590j0.SHA384;
                }
            } else {
                enumC1590j0 = EnumC1590j0.SHA1;
            }
        } else {
            enumC1590j0 = EnumC1590j0.UNKNOWN_HASH;
        }
        if (enumC1590j0 == null) {
            return EnumC1590j0.UNRECOGNIZED;
        }
        return enumC1590j0;
    }
}
