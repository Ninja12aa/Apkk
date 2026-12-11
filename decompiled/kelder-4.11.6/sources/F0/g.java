package F0;

import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.AbstractC0619b;
import androidx.datastore.preferences.protobuf.AbstractC0639w;
import androidx.datastore.preferences.protobuf.AbstractC0641y;
import androidx.datastore.preferences.protobuf.C0640x;
import androidx.datastore.preferences.protobuf.InterfaceC0642z;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.W;
import androidx.datastore.preferences.protobuf.X;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class g extends AbstractC0641y {
    private static final g DEFAULT_INSTANCE;
    private static volatile U PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC0642z strings_ = W.f5694V;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        AbstractC0641y.j(g.class, gVar);
    }

    public static void l(g gVar, Set set) {
        InterfaceC0642z interfaceC0642z = gVar.strings_;
        if (!((AbstractC0619b) interfaceC0642z).f5710S) {
            W w3 = (W) interfaceC0642z;
            int i5 = w3.f5696U;
            gVar.strings_ = w3.c(i5 == 0 ? 10 : i5 * 2);
        }
        RandomAccess randomAccess = gVar.strings_;
        Charset charset = A.f5644a;
        set.getClass();
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((W) randomAccess).f5696U);
        }
        W w6 = (W) randomAccess;
        int i6 = w6.f5696U;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (w6.f5696U - i6) + " is null.";
                for (int i7 = w6.f5696U - 1; i7 >= i6; i7--) {
                    w6.remove(i7);
                }
                throw new NullPointerException(str);
            }
            w6.add(obj);
        }
    }

    public static g m() {
        return DEFAULT_INSTANCE;
    }

    public static f o() {
        return (f) ((AbstractC0639w) DEFAULT_INSTANCE.c(5));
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
                return new X(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new g();
            case 4:
                return new f(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                U u5 = PARSER;
                if (u5 != null) {
                    return u5;
                }
                synchronized (g.class) {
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

    public final InterfaceC0642z n() {
        return this.strings_;
    }
}
