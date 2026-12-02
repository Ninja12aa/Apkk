package u0;

import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.AbstractC0701y;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C0686i;
import androidx.datastore.preferences.protobuf.C0689l;
import androidx.datastore.preferences.protobuf.C0693p;
import androidx.datastore.preferences.protobuf.E;
import androidx.datastore.preferences.protobuf.N;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.Z;
import androidx.datastore.preferences.protobuf.b0;
import androidx.datastore.preferences.protobuf.c0;
import androidx.datastore.preferences.protobuf.h0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends B {
    private static final e DEFAULT_INSTANCE;
    private static volatile X PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private N preferences_ = N.f5849L;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        B.j(e.class, eVar);
    }

    public static N l(e eVar) {
        N n6 = eVar.preferences_;
        if (!n6.f5850H) {
            eVar.preferences_ = n6.b();
        }
        return eVar.preferences_;
    }

    public static c n() {
        return (c) ((AbstractC0701y) DEFAULT_INSTANCE.c(A.NEW_BUILDER));
    }

    public static e o(FileInputStream fileInputStream) {
        e eVar = DEFAULT_INSTANCE;
        C0686i c0686i = new C0686i(fileInputStream);
        C0693p a6 = C0693p.a();
        B i6 = eVar.i();
        try {
            Z z3 = Z.f5873c;
            z3.getClass();
            c0 a7 = z3.a(i6.getClass());
            C0689l c0689l = (C0689l) c0686i.f5929b;
            if (c0689l == null) {
                c0689l = new C0689l(c0686i);
            }
            a7.h(i6, c0689l, a6);
            a7.b(i6);
            if (B.f(i6, true)) {
                return (e) i6;
            }
            throw new IOException(new h0().getMessage());
        } catch (E e5) {
            if (e5.f5838H) {
                throw new IOException(e5.getMessage(), e5);
            }
            throw e5;
        } catch (h0 e6) {
            throw new IOException(e6.getMessage());
        } catch (IOException e7) {
            if (e7.getCause() instanceof E) {
                throw ((E) e7.getCause());
            }
            throw new IOException(e7.getMessage(), e7);
        } catch (RuntimeException e8) {
            if (e8.getCause() instanceof E) {
                throw ((E) e8.getCause());
            }
            throw e8;
        }
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object, androidx.datastore.preferences.protobuf.X] */
    @Override // androidx.datastore.preferences.protobuf.B
    public final Object c(A a6) {
        X x6;
        switch (b.f13429a[a6.ordinal()]) {
            case 1:
                return new e();
            case 2:
                return new AbstractC0701y(DEFAULT_INSTANCE);
            case 3:
                return new b0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", d.f13430a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                X x7 = PARSER;
                if (x7 == null) {
                    synchronized (e.class) {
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
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return (byte) 1;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
