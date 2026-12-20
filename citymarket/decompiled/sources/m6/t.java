package m6;

import com.genexus.android.websockets.WebSocketClient;
import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.u0;
import h2.w0;
import java.util.Enumeration;
import java.util.Hashtable;
import org.sqldroid.SQLDroidDriver;

/* loaded from: classes.dex */
public class t extends k6.f {

    /* renamed from: n, reason: collision with root package name */
    private static Hashtable f31145n = new Hashtable();

    /* renamed from: o, reason: collision with root package name */
    private static boolean f31146o = false;

    /* renamed from: p, reason: collision with root package name */
    static boolean f31147p = false;

    /* renamed from: a, reason: collision with root package name */
    private Hashtable f31148a = new Hashtable();

    /* renamed from: b, reason: collision with root package name */
    private String f31149b;

    /* renamed from: c, reason: collision with root package name */
    public int f31150c;

    /* renamed from: d, reason: collision with root package name */
    public int f31151d;

    /* renamed from: e, reason: collision with root package name */
    public String f31152e;

    /* renamed from: f, reason: collision with root package name */
    public String f31153f;

    /* renamed from: g, reason: collision with root package name */
    public String f31154g;

    /* renamed from: h, reason: collision with root package name */
    public String f31155h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f31156i;

    /* renamed from: j, reason: collision with root package name */
    public int f31157j;

    /* renamed from: k, reason: collision with root package name */
    public v6.w f31158k;

    /* renamed from: l, reason: collision with root package name */
    private n6.j f31159l;

    /* renamed from: m, reason: collision with root package name */
    private n6.e f31160m;

    public t(String str, v6.w wVar) {
        this.f31158k = wVar;
        w0 w0Var = new w0(wVar, wVar.q("Client") ? "Client" : HttpHeaders.SERVER);
        this.f31151d = w0Var.t();
        this.f31150c = w0Var.z();
        this.f31152e = w0Var.w();
        n6.j jVar = new n6.j(wVar.i(str, "JDBC_LOG", ""), false, wVar.i(str, "JDBCUniqueName", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.f(str, "JDBCLogDetail", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED), wVar.i(str, "JDBCLogBuffer", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.i(str, "JDBCLogPath", ""), wVar.f(str, "JDBCLogLevel", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
        this.f31159l = jVar;
        jVar.e(str);
        if (this.f31159l.b() == 0) {
            this.f31160m = new n6.e(this.f31159l);
        }
        boolean c10 = h2.c.b().c();
        int i10 = 1;
        while (true) {
            try {
                String h10 = wVar.h(str, "DataSource" + d0.str(i10, 5, 0).trim());
                if (h10 == null) {
                    break;
                }
                String str2 = str + "|" + h10;
                this.f31159l.d(h10);
                f31146o = false;
                n6.a aVar = new n6.a(h10.toUpperCase(), "org.sqldroid.SQLDroidDriver", SQLDroidDriver.SQLDROID_PREFIX + b2.a.f5233a.n(), wVar.k(str2, "USER_ID", ""), wVar.k(str2, "USER_PASSWORD", ""), this.f31159l, wVar.i(str2, "USE_JDBC_DATASOURCE", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) && !c10 && (h2.c.b().h() || wVar.i(str2, "REMOTE_CALLS", "").toUpperCase().startsWith("HTTP")), wVar.i(str2, "USE_MULTI_JDBC_DATASOURCE", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.i(str2, "MULTI_JDBC_DATASOURCE_PROC", ""), wVar.i(str2, "JDBC_DATASOURCE", ""), wVar.f(str2, "MAX_CURSOR", "100"), wVar.i(str2, "ISOLATION_LEVEL", "CR").equals("CR") ? 1 : 0, wVar.i(str2, "XBASE_TINT", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.i(str2, "DBMS", "sqlserver"), wVar.i(str2, "CS_SCHEMA", ""), wVar.i(str2, "INITIALIZE_NEW", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.i(str2, "CS_LIBL400", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.i(str2, "CS_DBNAME", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.f(str2, "WAIT_RECORD", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.f(str2, "LOCK_RETRY", "10"), true, wVar.f(str2, "POOLSIZE_RW", "-1"), wVar.i(str2, "UnlimitedRWPool", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), false, wVar.f(str2, "POOLSIZE_RO", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.i(str2, "UnlimitedROPool", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.f(str2, "PoolROUsers", "-1"), wVar.i(str2, "POOL_STARTUP", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) && !c10, c10, f31146o, wVar.i(str2, "PoolRWEnabled", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.i(str2, "RecycleRO", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.f(str2, "RecycleROMin", "30"), wVar.i(str2, "RecycleRW", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED), wVar.f(str2, "RecycleRWMin", "30"), wVar.f(str2, "RecycleRWType", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
                aVar.f(this.f31159l.b() == 0 ? h() : new n6.e(this.f31159l));
                aVar.g(str);
                aVar.c();
                this.f31148a.put(h10.toUpperCase(), aVar);
                i10++;
            } catch (InternalError unused) {
            }
        }
        this.f31153f = wVar.i(str, "Archive", "");
        this.f31155h = wVar.h(str, "GXDB_LOCATION");
        this.f31154g = wVar.i(str, "AUTO_REMOTE", "");
        this.f31156i = wVar.i(str, "AutoReload", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        this.f31157j = (int) h2.g.J2(wVar.i(str, "GXDBType", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
        this.f31149b = str;
    }

    public static void a(int i10) {
        Enumeration elements = f31145n.elements();
        while (elements.hasMoreElements()) {
            Enumeration elements2 = ((t) elements.nextElement()).f31148a.elements();
            while (elements2.hasMoreElements()) {
                c cVar = new c((n6.a) elements2.nextElement(), i10);
                cVar.b();
                if (cVar.e() == 3) {
                    System.err.println(cVar.f());
                }
            }
        }
    }

    public static t b(u0 u0Var) {
        v6.w p10 = u0Var.r().p();
        String p11 = u0Var.p();
        if (p11 == null) {
            return null;
        }
        t tVar = (t) f31145n.get(p11);
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(p11, p10);
        f31145n.put(p11, tVar2);
        return tVar2;
    }

    public static void c(v6.w wVar) {
        if (f31147p) {
            return;
        }
        f31147p = true;
        String str = wVar.q("Client") ? "Client" : HttpHeaders.SERVER;
        String str2 = "";
        int i10 = 0;
        while (str2 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Namespace");
            i10++;
            sb2.append(i10);
            str2 = wVar.h(str, sb2.toString());
            if (str2 != null) {
                f31145n.put(str2, new t(str2, wVar));
            }
        }
    }

    public static void d(v6.w wVar) {
        String str = wVar.q("Client") ? "Client" : HttpHeaders.SERVER;
        String str2 = "";
        int i10 = 0;
        while (str2 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Namespace");
            i10++;
            sb2.append(i10);
            str2 = wVar.h(str, sb2.toString());
            if (str2 != null) {
                f31145n.put(str2, new t(str2, wVar));
            }
        }
    }

    public static boolean e() {
        return f31146o && w0.u().z() == 0;
    }

    public static t i(String str) {
        t tVar = (t) f31145n.get(str);
        if (tVar != null) {
            return tVar;
        }
        d(h2.h.a(null, "server.cfg", null));
        return (t) f31145n.get(str);
    }

    public n6.a f(String str) {
        return (n6.a) this.f31148a.get(str.toUpperCase());
    }

    public Enumeration g() {
        return this.f31148a.elements();
    }

    public n6.e h() {
        return this.f31160m;
    }
}
