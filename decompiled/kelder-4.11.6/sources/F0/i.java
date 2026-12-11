package F0;

import androidx.datastore.preferences.protobuf.AbstractC0626i;
import androidx.datastore.preferences.protobuf.AbstractC0639w;
import androidx.datastore.preferences.protobuf.AbstractC0641y;
import androidx.datastore.preferences.protobuf.C0625h;
import androidx.datastore.preferences.protobuf.C0640x;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.X;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class i extends AbstractC0641y {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final i DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile U PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        AbstractC0641y.j(i.class, iVar);
    }

    public static h D() {
        return (h) ((AbstractC0639w) DEFAULT_INSTANCE.c(5));
    }

    public static void l(i iVar, long j) {
        iVar.valueCase_ = 4;
        iVar.value_ = Long.valueOf(j);
    }

    public static void m(i iVar, String str) {
        iVar.getClass();
        str.getClass();
        iVar.valueCase_ = 5;
        iVar.value_ = str;
    }

    public static void n(i iVar, g gVar) {
        iVar.getClass();
        iVar.value_ = gVar;
        iVar.valueCase_ = 6;
    }

    public static void o(i iVar, double d4) {
        iVar.valueCase_ = 7;
        iVar.value_ = Double.valueOf(d4);
    }

    public static void p(i iVar, C0625h c0625h) {
        iVar.getClass();
        iVar.valueCase_ = 8;
        iVar.value_ = c0625h;
    }

    public static void q(i iVar, boolean z2) {
        iVar.valueCase_ = 1;
        iVar.value_ = Boolean.valueOf(z2);
    }

    public static void r(i iVar, float f6) {
        iVar.valueCase_ = 2;
        iVar.value_ = Float.valueOf(f6);
    }

    public static void s(i iVar, int i5) {
        iVar.valueCase_ = 3;
        iVar.value_ = Integer.valueOf(i5);
    }

    public static i v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.valueCase_ == 5 ? (String) this.value_ : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    public final g B() {
        return this.valueCase_ == 6 ? (g) this.value_ : g.m();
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

    @Override // androidx.datastore.preferences.protobuf.AbstractC0641y
    public final Object c(int i5) {
        U u3;
        switch (AbstractC1781v.j(i5)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new X(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", g.class});
            case 3:
                return new i();
            case 4:
                return new h(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U u5 = PARSER;
                if (u5 != null) {
                    return u5;
                }
                synchronized (i.class) {
                    try {
                        u3 = PARSER;
                        if (u3 == null) {
                            u3 = new C0640x();
                            PARSER = u3;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return u3;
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

    public final AbstractC0626i u() {
        return this.valueCase_ == 8 ? (AbstractC0626i) this.value_ : AbstractC0626i.f5737T;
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
