package q3;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.AbstractC0895x;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.EnumC0897z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q3.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1615w0 extends com.google.crypto.tink.shaded.protobuf.A {
    private static final C1615w0 DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.b0 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private AbstractC0880h value_ = AbstractC0880h.f7017L;

    static {
        C1615w0 c1615w0 = new C1615w0();
        DEFAULT_INSTANCE = c1615w0;
        com.google.crypto.tink.shaded.protobuf.A.t(C1615w0.class, c1615w0);
    }

    public static C1611u0 D() {
        return (C1611u0) DEFAULT_INSTANCE.h();
    }

    public static void w(C1615w0 c1615w0, String str) {
        c1615w0.getClass();
        str.getClass();
        c1615w0.typeUrl_ = str;
    }

    public static void x(C1615w0 c1615w0, C0879g c0879g) {
        c1615w0.getClass();
        c1615w0.value_ = c0879g;
    }

    public static void y(C1615w0 c1615w0, EnumC1613v0 enumC1613v0) {
        c1615w0.getClass();
        c1615w0.keyMaterialType_ = enumC1613v0.a();
    }

    public static C1615w0 z() {
        return DEFAULT_INSTANCE;
    }

    public final EnumC1613v0 A() {
        EnumC1613v0 enumC1613v0;
        int i6 = this.keyMaterialType_;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            enumC1613v0 = null;
                        } else {
                            enumC1613v0 = EnumC1613v0.REMOTE;
                        }
                    } else {
                        enumC1613v0 = EnumC1613v0.ASYMMETRIC_PUBLIC;
                    }
                } else {
                    enumC1613v0 = EnumC1613v0.ASYMMETRIC_PRIVATE;
                }
            } else {
                enumC1613v0 = EnumC1613v0.SYMMETRIC;
            }
        } else {
            enumC1613v0 = EnumC1613v0.UNKNOWN_KEYMATERIAL;
        }
        if (enumC1613v0 == null) {
            return EnumC1613v0.UNRECOGNIZED;
        }
        return enumC1613v0;
    }

    public final String B() {
        return this.typeUrl_;
    }

    public final AbstractC0880h C() {
        return this.value_;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [com.google.crypto.tink.shaded.protobuf.b0, java.lang.Object] */
    @Override // com.google.crypto.tink.shaded.protobuf.A
    public final Object i(EnumC0897z enumC0897z) {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var;
        switch (AbstractC1609t0.f12474a[enumC0897z.ordinal()]) {
            case 1:
                return new C1615w0();
            case 2:
                return new AbstractC0895x(DEFAULT_INSTANCE);
            case 3:
                return new com.google.crypto.tink.shaded.protobuf.g0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.b0 b0Var2 = PARSER;
                if (b0Var2 == null) {
                    synchronized (C1615w0.class) {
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
}
