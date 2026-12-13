package e0;

import B.j;
import androidx.datastore.preferences.protobuf.AbstractC0366b;
import androidx.datastore.preferences.protobuf.AbstractC0385v;
import androidx.datastore.preferences.protobuf.AbstractC0387x;
import androidx.datastore.preferences.protobuf.AbstractC0389z;
import androidx.datastore.preferences.protobuf.C0386w;
import androidx.datastore.preferences.protobuf.InterfaceC0388y;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.W;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: e0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0670g extends AbstractC0387x {
    private static final C0670g DEFAULT_INSTANCE;
    private static volatile T PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC0388y strings_ = V.f8912d;

    static {
        C0670g c0670g = new C0670g();
        DEFAULT_INSTANCE = c0670g;
        AbstractC0387x.j(C0670g.class, c0670g);
    }

    public static void l(C0670g c0670g, Set set) {
        InterfaceC0388y interfaceC0388y = c0670g.strings_;
        if (!((AbstractC0366b) interfaceC0388y).f8931a) {
            V v9 = (V) interfaceC0388y;
            int i9 = v9.f8914c;
            c0670g.strings_ = v9.v(i9 == 0 ? 10 : i9 * 2);
        }
        RandomAccess randomAccess = c0670g.strings_;
        Charset charset = AbstractC0389z.f9030a;
        set.getClass();
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((V) randomAccess).f8914c);
        }
        V v10 = (V) randomAccess;
        int i10 = v10.f8914c;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (v10.f8914c - i10) + " is null.";
                for (int i11 = v10.f8914c - 1; i11 >= i10; i11--) {
                    v10.remove(i11);
                }
                throw new NullPointerException(str);
            }
            v10.add(obj);
        }
    }

    public static C0670g m() {
        return DEFAULT_INSTANCE;
    }

    public static C0669f o() {
        return (C0669f) ((AbstractC0385v) DEFAULT_INSTANCE.c(5));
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
                return new W(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new C0670g();
            case 4:
                return new C0669f(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                T t6 = PARSER;
                if (t6 != null) {
                    return t6;
                }
                synchronized (C0670g.class) {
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

    public final InterfaceC0388y n() {
        return this.strings_;
    }
}
