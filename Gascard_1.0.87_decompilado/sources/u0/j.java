package u0;

import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.AbstractC0701y;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C0684g;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.b0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends B {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final j DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile X PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        j jVar = new j();
        DEFAULT_INSTANCE = jVar;
        B.j(j.class, jVar);
    }

    public static h D() {
        return (h) ((AbstractC0701y) DEFAULT_INSTANCE.c(A.NEW_BUILDER));
    }

    public static void l(j jVar, long j) {
        jVar.valueCase_ = 4;
        jVar.value_ = Long.valueOf(j);
    }

    public static void m(j jVar, String str) {
        jVar.getClass();
        jVar.valueCase_ = 5;
        jVar.value_ = str;
    }

    public static void n(j jVar, g gVar) {
        jVar.getClass();
        jVar.value_ = gVar;
        jVar.valueCase_ = 6;
    }

    public static void o(j jVar, double d6) {
        jVar.valueCase_ = 7;
        jVar.value_ = Double.valueOf(d6);
    }

    public static void p(j jVar, C0684g c0684g) {
        jVar.getClass();
        jVar.valueCase_ = 8;
        jVar.value_ = c0684g;
    }

    public static void q(j jVar, boolean z3) {
        jVar.valueCase_ = 1;
        jVar.value_ = Boolean.valueOf(z3);
    }

    public static void r(j jVar, float f2) {
        jVar.valueCase_ = 2;
        jVar.value_ = Float.valueOf(f2);
    }

    public static void s(j jVar, int i6) {
        jVar.valueCase_ = 3;
        jVar.value_ = Integer.valueOf(i6);
    }

    public static j v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        if (this.valueCase_ == 5) {
            return (String) this.value_;
        }
        return "";
    }

    public final g B() {
        if (this.valueCase_ == 6) {
            return (g) this.value_;
        }
        return g.m();
    }

    public final i C() {
        switch (this.valueCase_) {
            case 0:
                return i.VALUE_NOT_SET;
            case 1:
                return i.BOOLEAN;
            case 2:
                return i.FLOAT;
            case 3:
                return i.INTEGER;
            case 4:
                return i.LONG;
            case 5:
                return i.STRING;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                return i.STRING_SET;
            case DOUBLE_FIELD_NUMBER /* 7 */:
                return i.DOUBLE;
            case 8:
                return i.BYTES;
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object, androidx.datastore.preferences.protobuf.X] */
    @Override // androidx.datastore.preferences.protobuf.B
    public final Object c(A a6) {
        X x6;
        switch (b.f13429a[a6.ordinal()]) {
            case 1:
                return new j();
            case 2:
                return new AbstractC0701y(DEFAULT_INSTANCE);
            case 3:
                return new b0(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", g.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                X x7 = PARSER;
                if (x7 == null) {
                    synchronized (j.class) {
                        try {
                            X x8 = PARSER;
                            x6 = x8;
                            if (x8 == null) {
                                ?? obj = new Object();
                                PARSER = obj;
                                x6 = obj;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return x6;
                }
                return x7;
            case STRING_SET_FIELD_NUMBER /* 6 */:
                return (byte) 1;
            case DOUBLE_FIELD_NUMBER /* 7 */:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final C0684g u() {
        if (this.valueCase_ == 8) {
            return (C0684g) this.value_;
        }
        return C0684g.f5905M;
    }

    public final double w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
