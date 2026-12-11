package F0;

import androidx.datastore.preferences.protobuf.AbstractC0639w;
import androidx.datastore.preferences.protobuf.AbstractC0641y;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.C0628k;
import androidx.datastore.preferences.protobuf.C0630m;
import androidx.datastore.preferences.protobuf.C0634q;
import androidx.datastore.preferences.protobuf.C0640x;
import androidx.datastore.preferences.protobuf.K;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.Y;
import androidx.datastore.preferences.protobuf.e0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class e extends AbstractC0641y {
    private static final e DEFAULT_INSTANCE;
    private static volatile U PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private K preferences_ = K.f5667T;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        AbstractC0641y.j(e.class, eVar);
    }

    public static K l(e eVar) {
        K k6 = eVar.preferences_;
        if (!k6.f5668S) {
            eVar.preferences_ = k6.e();
        }
        return eVar.preferences_;
    }

    public static c n() {
        return (c) ((AbstractC0639w) DEFAULT_INSTANCE.c(5));
    }

    public static e o(FileInputStream fileInputStream) {
        e eVar = DEFAULT_INSTANCE;
        C0628k c0628k = new C0628k(fileInputStream);
        C0634q a3 = C0634q.a();
        AbstractC0641y i5 = eVar.i();
        try {
            V v3 = V.f5691c;
            v3.getClass();
            Y a6 = v3.a(i5.getClass());
            C0630m c0630m = (C0630m) c0628k.f5757b;
            if (c0630m == null) {
                c0630m = new C0630m(c0628k);
            }
            a6.h(i5, c0630m, a3);
            a6.b(i5);
            if (AbstractC0641y.f(i5, true)) {
                return (e) i5;
            }
            throw new C(new e0().getMessage());
        } catch (C e6) {
            if (e6.f5646S) {
                throw new C(e6.getMessage(), e6);
            }
            throw e6;
        } catch (e0 e7) {
            throw new C(e7.getMessage());
        } catch (IOException e8) {
            if (e8.getCause() instanceof C) {
                throw ((C) e8.getCause());
            }
            throw new C(e8.getMessage(), e8);
        } catch (RuntimeException e9) {
            if (e9.getCause() instanceof C) {
                throw ((C) e9.getCause());
            }
            throw e9;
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
                return new X(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", d.f1480a});
            case 3:
                return new e();
            case 4:
                return new c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U u5 = PARSER;
                if (u5 != null) {
                    return u5;
                }
                synchronized (e.class) {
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

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
