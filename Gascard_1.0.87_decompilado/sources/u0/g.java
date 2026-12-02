package u0;

import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.AbstractC0679b;
import androidx.datastore.preferences.protobuf.AbstractC0701y;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C;
import androidx.datastore.preferences.protobuf.D;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.b0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends B {
    private static final g DEFAULT_INSTANCE;
    private static volatile X PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C strings_ = a0.f5876Q;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        B.j(g.class, gVar);
    }

    public static void l(g gVar, Set set) {
        int i6;
        C c6 = gVar.strings_;
        if (!((AbstractC0679b) c6).f5879H) {
            a0 a0Var = (a0) c6;
            int i7 = a0Var.f5878M;
            if (i7 == 0) {
                i6 = 10;
            } else {
                i6 = i7 * 2;
            }
            gVar.strings_ = a0Var.f(i6);
        }
        RandomAccess randomAccess = gVar.strings_;
        Charset charset = D.f5836a;
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((a0) randomAccess).f5878M);
        }
        a0 a0Var2 = (a0) randomAccess;
        int i8 = a0Var2.f5878M;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (a0Var2.f5878M - i8) + " is null.";
                for (int i9 = a0Var2.f5878M - 1; i9 >= i8; i9--) {
                    a0Var2.remove(i9);
                }
                throw new NullPointerException(str);
            }
            a0Var2.add(obj);
        }
    }

    public static g m() {
        return DEFAULT_INSTANCE;
    }

    public static f o() {
        return (f) ((AbstractC0701y) DEFAULT_INSTANCE.c(A.NEW_BUILDER));
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object, androidx.datastore.preferences.protobuf.X] */
    @Override // androidx.datastore.preferences.protobuf.B
    public final Object c(A a6) {
        X x6;
        switch (b.f13429a[a6.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new AbstractC0701y(DEFAULT_INSTANCE);
            case 3:
                return new b0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                X x7 = PARSER;
                if (x7 == null) {
                    synchronized (g.class) {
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

    public final C n() {
        return this.strings_;
    }
}
