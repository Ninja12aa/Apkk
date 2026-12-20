package h2;

import com.genexus.android.websockets.WebSocketClient;
import java.io.File;
import java.util.Hashtable;

/* loaded from: classes.dex */
public class w0 implements l6.u {

    /* renamed from: g, reason: collision with root package name */
    public static Class f28590g;

    /* renamed from: a, reason: collision with root package name */
    public Byte f28591a;

    /* renamed from: b, reason: collision with root package name */
    protected v6.w f28592b;

    /* renamed from: c, reason: collision with root package name */
    protected String f28593c;

    /* renamed from: d, reason: collision with root package name */
    private String f28594d = null;

    /* renamed from: e, reason: collision with root package name */
    private Integer f28595e = null;

    /* renamed from: f, reason: collision with root package name */
    private Hashtable f28596f = new Hashtable();

    public w0(Class cls, String str, String str2) {
        this.f28593c = str2;
        this.f28592b = t6.c.d() ? h.a(cls, str, f28590g) : h.b(str);
    }

    public static w0 u() {
        try {
            return b.q();
        } catch (Exception unused) {
            return null;
        }
    }

    protected byte A(String str) {
        if (str.equals("CORBA")) {
            return (byte) 2;
        }
        if (str.equals("SUN_RMI")) {
            return (byte) 1;
        }
        if (str.equals("DCOM")) {
            return (byte) 3;
        }
        if (str.equals("VBROKER")) {
            return (byte) 8;
        }
        if (str.equals("HTTP_STATELESS")) {
            return (byte) 9;
        }
        if (str.equals("HTTP_STATEFUL")) {
            return (byte) 10;
        }
        return str.equals("BEST") ? (byte) 5 : (byte) 0;
    }

    @Override // l6.u
    public String a(String str, String str2) {
        return this.f28592b.i(this.f28593c, str, str2);
    }

    @Override // l6.u
    public int d() {
        return (int) g.J2(a("SUBMIT_POOL_SIZE", "3"));
    }

    @Override // l6.u
    public String f(String str) {
        String upperCase = str.toUpperCase();
        String str2 = (String) this.f28596f.get(upperCase);
        if (str2 != null) {
            return str2;
        }
        String lowerCase = a("EVENT_" + upperCase, "").trim().toLowerCase();
        this.f28596f.put(upperCase, lowerCase);
        return lowerCase;
    }

    @Override // l6.u
    public String i() {
        return x("NAME_SPACE");
    }

    @Override // l6.u
    public v6.w p() {
        return this.f28592b;
    }

    protected boolean q(Boolean bool, String str, String str2) {
        if (bool == null) {
            bool = new Boolean(!a(str, str2).equals(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
        }
        return bool.booleanValue();
    }

    protected byte r(Byte b10, String str) {
        if (b10 == null) {
            try {
                b10 = new Byte(x(str));
            } catch (NumberFormatException unused) {
                throw new InternalError("Illegal format in model.properties - " + str);
            }
        }
        return b10.byteValue();
    }

    public String s() {
        String t10 = b2.a.f5233a.t();
        this.f28594d = t10;
        if (!t10.equals("")) {
            String str = this.f28594d;
            String str2 = File.separator;
            if (!str.endsWith(str2)) {
                this.f28594d += str2;
            }
        }
        return this.f28594d;
    }

    public int t() {
        return (int) g.J2(a("CONN_TIMEOUT", "300"));
    }

    public String v() {
        return a("Theme", "").trim();
    }

    public String w() {
        return a("NAME_HOST", "");
    }

    protected String x(String str) {
        String h10 = this.f28592b.h(this.f28593c, str);
        if (h10 == null) {
            System.err.println("Can't find key " + str);
            new Throwable().printStackTrace();
        }
        return h10;
    }

    public String y(String str, String str2, String str3) {
        return this.f28592b.i(str, str2, str3);
    }

    public byte z() {
        if (this.f28591a == null) {
            this.f28591a = new Byte(A(x("REMOTE_CALLS").toUpperCase()));
        }
        return this.f28591a.byteValue();
    }

    public w0(v6.w wVar, String str) {
        this.f28592b = wVar;
        this.f28593c = str;
    }
}
