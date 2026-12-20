package h2;

import com.genexus.android.websockets.WebSocketClient;
import com.medallia.digital.mobilesdk.o2;
import java.util.Hashtable;

/* loaded from: classes.dex */
public final class f extends w0 implements l6.a {

    /* renamed from: o, reason: collision with root package name */
    static Integer f28465o;

    /* renamed from: h, reason: collision with root package name */
    private Byte f28467h;

    /* renamed from: i, reason: collision with root package name */
    private Character f28468i;

    /* renamed from: j, reason: collision with root package name */
    private Boolean f28469j;

    /* renamed from: k, reason: collision with root package name */
    private Boolean f28470k;

    /* renamed from: l, reason: collision with root package name */
    private l0 f28471l;

    /* renamed from: m, reason: collision with root package name */
    int f28472m;

    /* renamed from: n, reason: collision with root package name */
    private static Hashtable f28464n = new Hashtable();

    /* renamed from: p, reason: collision with root package name */
    private static final Object f28466p = new Object();

    private f(Class cls, String str) {
        super(cls, str, "Client");
        this.f28471l = l0.UNDEFINED;
        this.f28472m = 9999;
    }

    public static f C(Class cls) {
        String I0 = g.I0(cls);
        f fVar = (f) f28464n.get(I0);
        if (fVar == null) {
            fVar = new f(cls, c.b().c() ? "reorg.cfg" : "client.cfg");
            f28464n.put(I0, fVar);
        }
        return fVar;
    }

    public boolean B() {
        return this.f28592b.i(this.f28593c, "BLANK_EMPTY_DATE", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
    }

    public int D() {
        if (f28465o == null) {
            synchronized (f28466p) {
                try {
                    if (f28465o == null) {
                        int parseInt = Integer.parseInt(this.f28592b.i(this.f28593c, "StorageTimeZone", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
                        if (parseInt == this.f28472m) {
                            Integer num = new Integer(parseInt);
                            f28465o = num;
                            return num.intValue();
                        }
                        Integer num2 = new Integer(((parseInt / 100) * 60) + (parseInt % 100));
                        f28465o = num2;
                        return num2.intValue();
                    }
                } finally {
                }
            }
        }
        return f28465o.intValue();
    }

    public boolean E() {
        return D() != this.f28472m;
    }

    @Override // l6.a
    public String b() {
        return x("DATE_FMT").toLowerCase();
    }

    @Override // l6.a
    public String c() {
        return x("PACKAGE");
    }

    @Override // l6.a
    public boolean e() {
        if (b.f28422k) {
            return false;
        }
        return q(this.f28470k, "MDI_FORMS", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
    }

    @Override // l6.a
    public boolean g() {
        if (this.f28469j == null) {
            this.f28469j = new Boolean(a("SDI_CLOSING_FIX", "N").equalsIgnoreCase("Y"));
        }
        return this.f28469j.booleanValue();
    }

    @Override // l6.a
    public char h() {
        if (this.f28468i == null) {
            this.f28468i = new Character(x("DECIMAL_POINT").charAt(0));
        }
        return this.f28468i.charValue();
    }

    @Override // l6.a
    public String j() {
        return x("VER_STAMP");
    }

    @Override // l6.a
    public boolean k() {
        return this.f28592b.i(this.f28592b.h(this.f28593c, "Namespace1"), "JDBCLogEnabled", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
    }

    @Override // l6.a
    public String l() {
        return x("LANGUAGE");
    }

    @Override // l6.a
    public byte m() {
        return r(this.f28467h, "YEAR_LIMIT");
    }

    @Override // l6.a
    public String n() {
        String x10 = x("TIME_FMT");
        return x10.equals("default") ? "" : x10;
    }

    @Override // l6.a
    public String o() {
        String i10 = this.f28592b.i(this.f28593c, "WEB_IMAGE_DIR", "");
        if (i10.endsWith(o2.f23978c) || i10.endsWith("\\") || i10.equals("")) {
            return i10;
        }
        return i10 + o2.f23978c;
    }

    public f(v6.w wVar) {
        super(wVar, "Client");
        this.f28471l = l0.UNDEFINED;
        this.f28472m = 9999;
    }
}
