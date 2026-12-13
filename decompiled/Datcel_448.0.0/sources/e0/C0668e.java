package e0;

import B.j;
import androidx.datastore.preferences.protobuf.AbstractC0385v;
import androidx.datastore.preferences.protobuf.AbstractC0387x;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C0375k;
import androidx.datastore.preferences.protobuf.C0376l;
import androidx.datastore.preferences.protobuf.C0380p;
import androidx.datastore.preferences.protobuf.C0386w;
import androidx.datastore.preferences.protobuf.J;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.W;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.d0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* renamed from: e0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0668e extends AbstractC0387x {
    private static final C0668e DEFAULT_INSTANCE;
    private static volatile T PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private J preferences_ = J.f8886b;

    static {
        C0668e c0668e = new C0668e();
        DEFAULT_INSTANCE = c0668e;
        AbstractC0387x.j(C0668e.class, c0668e);
    }

    public static J l(C0668e c0668e) {
        J j9 = c0668e.preferences_;
        if (!j9.f8887a) {
            c0668e.preferences_ = j9.b();
        }
        return c0668e.preferences_;
    }

    public static C0666c n() {
        return (C0666c) ((AbstractC0385v) DEFAULT_INSTANCE.c(5));
    }

    public static C0668e o(FileInputStream fileInputStream) {
        C0668e c0668e = DEFAULT_INSTANCE;
        C0375k c0375k = new C0375k(fileInputStream);
        C0380p a2 = C0380p.a();
        AbstractC0387x i9 = c0668e.i();
        try {
            U u6 = U.f8909c;
            u6.getClass();
            X a4 = u6.a(i9.getClass());
            C0376l c0376l = (C0376l) c0375k.f2060b;
            if (c0376l == null) {
                c0376l = new C0376l(c0375k);
            }
            a4.g(i9, c0376l, a2);
            a4.b(i9);
            if (AbstractC0387x.f(i9, true)) {
                return (C0668e) i9;
            }
            throw new B(new d0().getMessage());
        } catch (B e9) {
            if (e9.f8864a) {
                throw new B(e9.getMessage(), e9);
            }
            throw e9;
        } catch (d0 e10) {
            throw new B(e10.getMessage());
        } catch (IOException e11) {
            if (e11.getCause() instanceof B) {
                throw ((B) e11.getCause());
            }
            throw new B(e11.getMessage(), e11);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof B) {
                throw ((B) e12.getCause());
            }
            throw e12;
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
                return new W(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC0667d.f11509a});
            case 3:
                return new C0668e();
            case 4:
                return new C0666c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                T t6 = PARSER;
                if (t6 != null) {
                    return t6;
                }
                synchronized (C0668e.class) {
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

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
