package e0;

import B.j;
import androidx.datastore.preferences.protobuf.AbstractC0373i;
import androidx.datastore.preferences.protobuf.AbstractC0385v;
import androidx.datastore.preferences.protobuf.AbstractC0387x;
import androidx.datastore.preferences.protobuf.C0372h;
import androidx.datastore.preferences.protobuf.C0386w;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.W;
import org.apache.tika.utils.StringUtils;

/* renamed from: e0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0672i extends AbstractC0387x {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C0672i DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile T PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C0672i c0672i = new C0672i();
        DEFAULT_INSTANCE = c0672i;
        AbstractC0387x.j(C0672i.class, c0672i);
    }

    public static C0671h D() {
        return (C0671h) ((AbstractC0385v) DEFAULT_INSTANCE.c(5));
    }

    public static void l(C0672i c0672i, long j9) {
        c0672i.valueCase_ = 4;
        c0672i.value_ = Long.valueOf(j9);
    }

    public static void m(C0672i c0672i, String str) {
        c0672i.getClass();
        str.getClass();
        c0672i.valueCase_ = 5;
        c0672i.value_ = str;
    }

    public static void n(C0672i c0672i, C0670g c0670g) {
        c0672i.getClass();
        c0672i.value_ = c0670g;
        c0672i.valueCase_ = 6;
    }

    public static void o(C0672i c0672i, double d4) {
        c0672i.valueCase_ = 7;
        c0672i.value_ = Double.valueOf(d4);
    }

    public static void p(C0672i c0672i, C0372h c0372h) {
        c0672i.getClass();
        c0672i.valueCase_ = 8;
        c0672i.value_ = c0372h;
    }

    public static void q(C0672i c0672i, boolean z8) {
        c0672i.valueCase_ = 1;
        c0672i.value_ = Boolean.valueOf(z8);
    }

    public static void r(C0672i c0672i, float f9) {
        c0672i.valueCase_ = 2;
        c0672i.value_ = Float.valueOf(f9);
    }

    public static void s(C0672i c0672i, int i9) {
        c0672i.valueCase_ = 3;
        c0672i.value_ = Integer.valueOf(i9);
    }

    public static C0672i v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.valueCase_ == 5 ? (String) this.value_ : StringUtils.EMPTY;
    }

    public final C0670g B() {
        return this.valueCase_ == 6 ? (C0670g) this.value_ : C0670g.m();
    }

    public final int C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0387x
    public final Object c(int i9) {
        T t5;
        switch (j.d(i9)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new W(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C0670g.class});
            case 3:
                return new C0672i();
            case 4:
                return new C0671h(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                T t6 = PARSER;
                if (t6 != null) {
                    return t6;
                }
                synchronized (C0672i.class) {
                    try {
                        t5 = PARSER;
                        if (t5 == null) {
                            t5 = new C0386w();
                            PARSER = t5;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return t5;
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

    public final AbstractC0373i u() {
        return this.valueCase_ == 8 ? (AbstractC0373i) this.value_ : AbstractC0373i.f8956b;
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
