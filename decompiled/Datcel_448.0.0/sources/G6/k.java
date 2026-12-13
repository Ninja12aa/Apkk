package G6;

import com.google.protobuf.AbstractC0637u;
import com.google.protobuf.AbstractC0639w;
import com.google.protobuf.C0620d0;
import com.google.protobuf.C0638v;
import com.google.protobuf.InterfaceC0614a0;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class k extends AbstractC0639w {
    private static final k DEFAULT_INSTANCE;
    public static final int FORMATNOTE_FIELD_NUMBER = 4;
    public static final int FORMAT_FIELD_NUMBER = 3;
    private static volatile InterfaceC0614a0 PARSER = null;
    public static final int RAWCONTENT_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int format_;
    private int type_;
    private String rawContent_ = StringUtils.EMPTY;
    private String formatNote_ = StringUtils.EMPTY;

    static {
        k kVar = new k();
        DEFAULT_INSTANCE = kVar;
        AbstractC0639w.k(k.class, kVar);
    }

    public static void m(k kVar, i iVar) {
        kVar.getClass();
        kVar.type_ = iVar.a();
    }

    public static void n(k kVar, String str) {
        kVar.getClass();
        str.getClass();
        kVar.rawContent_ = str;
    }

    public static void o(k kVar, e eVar) {
        kVar.getClass();
        kVar.format_ = eVar.a();
    }

    public static void p(k kVar, String str) {
        kVar.getClass();
        str.getClass();
        kVar.formatNote_ = str;
    }

    public static j q() {
        return (j) ((AbstractC0637u) DEFAULT_INSTANCE.d(5));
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
                return new C0620d0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f\u0004Ȉ", new Object[]{"type_", "rawContent_", "format_", "formatNote_"});
            case 3:
                return new k();
            case 4:
                return new j(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0614a0 interfaceC0614a02 = PARSER;
                if (interfaceC0614a02 != null) {
                    return interfaceC0614a02;
                }
                synchronized (k.class) {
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
}
