package G6;

import com.google.protobuf.AbstractC0637u;
import com.google.protobuf.AbstractC0639w;
import com.google.protobuf.C0620d0;
import com.google.protobuf.C0638v;
import com.google.protobuf.InterfaceC0614a0;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class d extends AbstractC0639w {
    public static final int APPBARTITLE_FIELD_NUMBER = 3;
    public static final int ASPECTTOLERANCE_FIELD_NUMBER = 1;
    private static final d DEFAULT_INSTANCE;
    private static volatile InterfaceC0614a0 PARSER = null;
    public static final int USEAUTOFOCUS_FIELD_NUMBER = 2;
    private String appBarTitle_ = StringUtils.EMPTY;
    private double aspectTolerance_;
    private boolean useAutoFocus_;

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        AbstractC0639w.k(d.class, dVar);
    }

    public static void m(d dVar) {
        dVar.aspectTolerance_ = 0.5d;
    }

    public static void n(d dVar) {
        dVar.useAutoFocus_ = true;
    }

    public static d q() {
        return DEFAULT_INSTANCE;
    }

    public static c s() {
        return (c) ((AbstractC0637u) DEFAULT_INSTANCE.d(5));
    }

    @Override // com.google.protobuf.AbstractC0639w
    public final Object d(int i9) {
        InterfaceC0614a0 interfaceC0614a0;
        switch (B.j.d(i9)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0620d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0000\u0002\u0007\u0003Ȉ", new Object[]{"aspectTolerance_", "useAutoFocus_", "appBarTitle_"});
            case 3:
                return new d();
            case 4:
                return new c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0614a0 interfaceC0614a02 = PARSER;
                if (interfaceC0614a02 != null) {
                    return interfaceC0614a02;
                }
                synchronized (d.class) {
                    try {
                        interfaceC0614a0 = PARSER;
                        if (interfaceC0614a0 == null) {
                            interfaceC0614a0 = new C0638v();
                            PARSER = interfaceC0614a0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC0614a0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final String o() {
        return this.appBarTitle_;
    }

    public final double p() {
        return this.aspectTolerance_;
    }

    public final boolean r() {
        return this.useAutoFocus_;
    }
}
