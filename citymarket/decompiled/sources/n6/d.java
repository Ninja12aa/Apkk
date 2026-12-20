package n6;

import com.genexus.android.websockets.WebSocketClient;
import h2.u0;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.NClob;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Savepoint;
import java.sql.Statement;
import java.sql.Struct;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes.dex */
public final class d extends k6.c implements Connection {
    private static final boolean A = h2.j.f28512a;

    /* renamed from: a, reason: collision with root package name */
    private Connection f31658a;

    /* renamed from: b, reason: collision with root package name */
    private int f31659b;

    /* renamed from: c, reason: collision with root package name */
    private int f31660c;

    /* renamed from: d, reason: collision with root package name */
    private int f31661d;

    /* renamed from: e, reason: collision with root package name */
    private Date f31662e;

    /* renamed from: f, reason: collision with root package name */
    private String f31663f;

    /* renamed from: g, reason: collision with root package name */
    private a f31664g;

    /* renamed from: h, reason: collision with root package name */
    private k f31665h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f31666i;

    /* renamed from: j, reason: collision with root package name */
    private e f31667j;

    /* renamed from: k, reason: collision with root package name */
    private long f31668k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f31669l;

    /* renamed from: m, reason: collision with root package name */
    private u0 f31670m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f31671n;

    /* renamed from: o, reason: collision with root package name */
    protected String f31672o;

    /* renamed from: p, reason: collision with root package name */
    protected String f31673p;

    /* renamed from: q, reason: collision with root package name */
    protected String f31674q;

    /* renamed from: r, reason: collision with root package name */
    protected String f31675r;

    /* renamed from: s, reason: collision with root package name */
    protected Properties f31676s;

    /* renamed from: t, reason: collision with root package name */
    protected SQLException f31677t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f31678u;

    /* renamed from: v, reason: collision with root package name */
    private long f31679v;

    /* renamed from: w, reason: collision with root package name */
    int f31680w;

    /* renamed from: x, reason: collision with root package name */
    boolean f31681x;

    /* renamed from: y, reason: collision with root package name */
    boolean f31682y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f31683z;

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(2:43|44)|3|(8:5|(1:7)|8|(1:10)|11|(1:13)|14|(1:16))|17|(1:21)|22|(1:24)(8:(1:39)|40|(1:42)|26|27|(1:29)|31|32)|25|26|27|(0)|31|32) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x01c6, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x01c7, code lost:
    
        X(2, "Error setting transaction isolation to " + d(r10.f31631i));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01e5, code lost:
    
        if (N() != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01e7, code lost:
    
        Y(r7, r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01bc A[Catch: SQLException -> 0x01c6, TRY_LEAVE, TryCatch #1 {SQLException -> 0x01c6, blocks: (B:27:0x01ae, B:29:0x01bc), top: B:26:0x01ae }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    d(u0 u0Var, int i10, String str, String str2, a aVar) {
        boolean z10;
        this.f31659b = -1;
        this.f31660c = -1;
        this.f31666i = new ArrayList();
        this.f31678u = false;
        this.f31679v = 0L;
        this.f31680w = 0;
        this.f31681x = true;
        this.f31682y = false;
        this.f31683z = true;
        this.f31661d = Thread.currentThread().hashCode();
        this.f31659b = i10;
        this.f31664g = aVar;
        this.f31670m = u0Var;
        if (System.getProperty("gx.jdbclog") != null) {
            try {
                DriverManager.setLogStream(new PrintStream(new FileOutputStream("_gx_jdbc_driver_log.log")));
            } catch (IOException unused) {
            }
        }
        this.f31662e = aVar.f31636n.l();
        aVar.d(this);
        if (u0Var != null) {
            if (u0Var.r().a("CompatibleEmptyStringAsNull", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) {
                g.f31694o = false;
            }
            if (u0Var.r().a("AvoidDataTruncationError", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) {
                g.f31695p = true;
            }
            if (u0Var.r().a("LongVarCharAsOracleLong", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) {
                h.f31705h = true;
                g.f31693n = true;
            }
            a aVar2 = (a) u0Var.d(i10, aVar);
            if (aVar2 != null) {
                aVar = aVar2;
            }
        }
        g(aVar.f31627e, aVar.f31628f, str, str2);
        if (A && N()) {
            F().l(this.f31658a.getWarnings());
            DatabaseMetaData metaData = this.f31658a.getMetaData();
            X(2, "Connected to     : " + metaData.getURL());
            X(2, "                   " + aVar.f31628f);
            X(2, "Connection class : " + this.f31658a.getClass().getName());
            X(2, "Database         : " + metaData.getDatabaseProductName() + " version " + metaData.getDatabaseProductVersion());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Driver           : ");
            sb2.append(metaData.getDriverName());
            X(2, sb2.toString());
            X(2, "Version          : " + metaData.getDriverVersion());
            X(2, "GX DBMS          : " + aVar.f31636n);
            X(2, "DataStore        : " + aVar.f30173a);
        }
        this.f31671n = true;
        if (!h2.c.b().c()) {
            if (u0Var != null) {
                u0Var.c(i10, aVar);
            }
            z10 = this.f31671n ? !aVar.f31632j : z10;
            if (this.f31658a.getTransactionIsolation() != d(aVar.f31631i)) {
                setTransactionIsolation(d(aVar.f31631i));
            }
            this.f31663f = str;
            this.f31668k = System.currentTimeMillis();
            aVar.f31636n.m(this);
        }
        z10 = aVar.f31636n.i();
        setAutoCommit(z10);
        if (this.f31658a.getTransactionIsolation() != d(aVar.f31631i)) {
        }
        this.f31663f = str;
        this.f31668k = System.currentTimeMillis();
        aVar.f31636n.m(this);
    }

    private int d(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        System.err.println("Invalid isolation level " + i10);
        return 0;
    }

    private boolean d0(String str) {
        StringBuilder sb2;
        String str2;
        try {
            DriverManager.registerDriver((Driver) Class.forName(str).newInstance());
            return true;
        } catch (ClassNotFoundException unused) {
            sb2 = new StringBuilder();
            str2 = "registerDriver/ClassNotFoundException : ";
            sb2.append(str2);
            sb2.append(str);
            X(2, sb2.toString());
            return false;
        } catch (IllegalAccessException unused2) {
            sb2 = new StringBuilder();
            str2 = "registerDriver/IllegalAccessException : ";
            sb2.append(str2);
            sb2.append(str);
            X(2, sb2.toString());
            return false;
        } catch (InstantiationException unused3) {
            sb2 = new StringBuilder();
            str2 = "registerDriver/InstantiationException : ";
            sb2.append(str2);
            sb2.append(str);
            X(2, sb2.toString());
            return false;
        } catch (SQLException e10) {
            sb2 = new StringBuilder();
            sb2.append("registerDriver/SQLException : ");
            sb2.append(e10.getMessage());
            sb2.append(" - SQLState ");
            sb2.append(e10.getSQLState());
            sb2.append(" - Error ");
            sb2.append(e10.getErrorCode());
            X(2, sb2.toString());
            return false;
        }
    }

    private void e() {
        try {
            j();
            rollback();
            this.f31658a.setAutoCommit(true);
        } finally {
            this.f31658a.close();
        }
    }

    private void f() {
        this.f31664g.f31636n.f(this.f31658a);
    }

    private void g(String str, String str2, String str3, String str4) {
        a aVar = this.f31664g;
        if (aVar != null) {
            aVar.f31636n.r(aVar);
        }
        try {
            h(str, str2, str3, str4);
            if (this.f31664g != null) {
                this.f31665h = new k(this.f31664g.f31633k, this);
            }
        } catch (SQLException e10) {
            if (this.f31664g.f31636n.k(e10)) {
                return;
            }
            if (h2.b.x()) {
                PrintStream printStream = System.err;
                printStream.println("Error connecting to database at " + new Date());
                printStream.println("Driver  : " + str);
                printStream.println("URL     : " + str2);
                printStream.println("User    : " + str3);
                printStream.println("Error   : " + e10.getMessage());
                printStream.println("Connection : " + this.f31658a);
                try {
                    printStream.println("Java classpath    : " + System.getProperty("java.class.path"));
                } catch (SecurityException unused) {
                }
            }
            if (!A) {
                throw e10;
            }
            if (!N()) {
                throw e10;
            }
            Y(this.f31659b, e10);
            throw e10;
        }
    }

    private void h(String str, String str2, String str3, String str4) {
        this.f31675r = str;
        this.f31672o = str2;
        this.f31673p = str3;
        this.f31674q = str4;
        this.f31676s = new Properties();
        if (A && N()) {
            X(2, "Trying to connect to : Driver  : " + str);
            X(2, "                       URL     : " + str2);
            X(2, "                       User    : " + str3);
        }
        d0(str);
        this.f31676s.put("user", str3);
        this.f31676s.put("password", str4);
        a aVar = this.f31664g;
        if (aVar != null) {
            aVar.f31636n.q(this.f31676s);
        }
        try {
            this.f31658a = DriverManager.getConnection(this.f31672o, this.f31676s);
        } catch (SQLException e10) {
            this.f31677t = e10;
        }
        SQLException sQLException = this.f31677t;
        if (sQLException != null) {
            throw sQLException;
        }
    }

    private void l0() {
        this.f31664g.f31636n.o(this.f31658a);
    }

    public int C() {
        return this.f31659b;
    }

    public e F() {
        return this.f31667j;
    }

    final Date G() {
        return this.f31664g.f31636n.l();
    }

    public synchronized PreparedStatement J(String str, String str2, boolean z10, int i10) {
        return M(str, str2, z10, i10, false);
    }

    public synchronized PreparedStatement M(String str, String str2, boolean z10, int i10, boolean z11) {
        return this.f31665h.d(i10, str, str2, z10, false, z11);
    }

    boolean N() {
        if (!A || F() == null) {
            return false;
        }
        return F().f();
    }

    boolean O(Date date) {
        return h2.g.V1(date).equals(this.f31662e);
    }

    boolean P(Date date) {
        return date.equals(this.f31662e);
    }

    void V(int i10, Object obj, String str) {
        if (A) {
            F().g(i10, obj, this.f31659b, str);
        }
    }

    void X(int i10, String str) {
        if (A) {
            F().g(i10, this, this.f31659b, str);
        }
    }

    void Y(int i10, Exception exc) {
        if (A) {
            F().j(i10, exc, this);
        }
    }

    @Override // k6.c
    public PreparedStatement a(String str, String str2, boolean z10) {
        return M(str, str2, z10, this.f31659b, false);
    }

    public c a0(String str, int i10) {
        return new c(this.f31658a.prepareCall(str), this, i10, str);
    }

    @Override // k6.c
    public synchronized void b(m6.b bVar) {
        X(2, "re preparing statement " + bVar.c());
        this.f31665h.c((g) bVar.d());
        this.f31665h.e((g) J(bVar.b(), bVar.c(), bVar.e(), this.f31659b));
    }

    public PreparedStatement b0(String str, int i10, String str2, boolean z10) {
        if (!A) {
            return new g(this.f31658a.prepareStatement(str), this, i10, str, str2, z10);
        }
        X(2, "prepareStatement - sql = " + str);
        try {
            g gVar = new g(this.f31658a.prepareStatement(str), this, i10, str, str2, z10);
            X(2, "prepareStatement - id  = " + e.e(gVar));
            return gVar;
        } catch (SQLException e10) {
            if (N()) {
                Y(i10, e10);
            }
            throw e10;
        }
    }

    @Override // k6.c
    public void c() {
        this.f31669l = true;
    }

    @Override // java.sql.Connection
    public void clearWarnings() {
        this.f31658a.clearWarnings();
    }

    @Override // k6.c, java.sql.Connection, java.lang.AutoCloseable
    public void close() {
        if (A) {
            X(2, "close");
            try {
                e();
                n();
                F().b(2);
            } catch (SQLException e10) {
                if (N()) {
                    Y(this.f31659b, e10);
                }
                throw e10;
            }
        } else {
            e();
        }
        this.f31659b = -1;
    }

    @Override // java.sql.Connection
    public void commit() {
        k();
        if (!A) {
            f();
            return;
        }
        X(2, "commit");
        try {
            f();
        } catch (SQLException e10) {
            if (N()) {
                Y(this.f31659b, e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Connection
    public Array createArrayOf(String str, Object[] objArr) {
        return null;
    }

    @Override // java.sql.Connection
    public Blob createBlob() {
        return null;
    }

    @Override // java.sql.Connection
    public Clob createClob() {
        return null;
    }

    @Override // java.sql.Connection
    public NClob createNClob() {
        return null;
    }

    @Override // java.sql.Connection
    public SQLXML createSQLXML() {
        return null;
    }

    @Override // k6.c, java.sql.Connection
    public Statement createStatement() {
        return i(this.f31659b);
    }

    @Override // java.sql.Connection
    public Struct createStruct(String str, Object[] objArr) {
        return null;
    }

    public boolean equals(Object obj) {
        Connection connection;
        return (!(obj instanceof d) || (connection = this.f31658a) == null || obj == null) ? super.equals(obj) : connection.equals(((d) obj).f31658a);
    }

    @Override // java.sql.Connection
    public boolean getAutoCommit() {
        return this.f31658a.getAutoCommit();
    }

    @Override // java.sql.Connection
    public String getCatalog() {
        return this.f31658a.getCatalog();
    }

    @Override // java.sql.Connection
    public String getClientInfo(String str) {
        return null;
    }

    @Override // java.sql.Connection
    public int getHoldability() {
        return this.f31658a.getHoldability();
    }

    @Override // java.sql.Connection
    public DatabaseMetaData getMetaData() {
        return this.f31658a.getMetaData();
    }

    @Override // java.sql.Connection
    public int getTransactionIsolation() {
        return this.f31658a.getTransactionIsolation();
    }

    @Override // java.sql.Connection
    public Map getTypeMap() {
        return null;
    }

    @Override // k6.c
    public String getUserName() {
        String userName;
        boolean z10 = A;
        if (z10) {
            X(0, "getUserName");
            try {
                userName = getMetaData().getUserName();
                X(0, "getUserName returned " + userName);
            } catch (SQLException e10) {
                if (N()) {
                    Y(this.f31659b, e10);
                }
                throw e10;
            }
        } else {
            userName = getMetaData().getUserName();
        }
        if (userName == null) {
            userName = this.f31663f;
            if (z10) {
                X(2, "getUserName - using connected user");
            }
        }
        return userName;
    }

    @Override // java.sql.Connection
    public SQLWarning getWarnings() {
        return this.f31658a.getWarnings();
    }

    public int hashCode() {
        Connection connection = this.f31658a;
        return connection != null ? connection.hashCode() : super.hashCode();
    }

    public Statement i(int i10) {
        if (!A) {
            i iVar = new i(this.f31658a.createStatement(), this, i10);
            try {
                if (r().j()) {
                    iVar.setQueryTimeout(0);
                }
            } catch (SQLException unused) {
            }
            return iVar;
        }
        X(2, "createStatement");
        try {
            i iVar2 = new i(this.f31658a.createStatement(), this, i10);
            try {
                if (r().j()) {
                    iVar2.setQueryTimeout(0);
                }
            } catch (SQLException unused2) {
            }
            return iVar2;
        } catch (SQLException e10) {
            if (N()) {
                Y(i10, e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Connection
    public boolean isClosed() {
        if (!A) {
            return this.f31658a.isClosed();
        }
        X(0, "isClosed");
        try {
            return this.f31658a.isClosed();
        } catch (SQLException e10) {
            if (N()) {
                Y(this.f31659b, e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Connection
    public boolean isReadOnly() {
        return this.f31658a.isReadOnly();
    }

    @Override // java.sql.Connection
    public boolean isValid(int i10) {
        return true;
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class cls) {
        return true;
    }

    public void j() {
        this.f31665h.b();
    }

    public void k() {
        X(2, "Scanning " + this.f31666i.size() + " batch Stmts with pending updates");
        if (this.f31666i.size() <= 0) {
            this.f31666i.clear();
        } else {
            android.support.v4.media.session.b.a(this.f31666i.get(0));
            throw null;
        }
    }

    void n() {
        if (A) {
            F().d();
        }
    }

    @Override // java.sql.Connection
    public String nativeSQL(String str) {
        return this.f31658a.nativeSQL(str);
    }

    public u0 p() {
        return this.f31670m;
    }

    @Override // java.sql.Connection
    public CallableStatement prepareCall(String str) {
        return a0(str, this.f31659b);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str) {
        return b0(str, this.f31659b, "", false);
    }

    f r() {
        return this.f31664g.f31636n;
    }

    void r0(e eVar) {
        this.f31667j = eVar;
    }

    @Override // java.sql.Connection
    public void releaseSavepoint(Savepoint savepoint) {
        this.f31658a.releaseSavepoint(savepoint);
    }

    @Override // java.sql.Connection
    public void rollback() {
        if (!A) {
            l0();
            return;
        }
        X(2, "rollback");
        try {
            l0();
        } catch (SQLException e10) {
            if (N()) {
                Y(this.f31659b, e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Connection
    public void setAutoCommit(boolean z10) {
        if (!A) {
            this.f31658a.setAutoCommit(z10);
            return;
        }
        X(2, "setAutoCommit - autoCommit = " + z10);
        try {
            this.f31658a.setAutoCommit(z10);
        } catch (SQLException e10) {
            if (N()) {
                Y(this.f31659b, e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Connection
    public void setCatalog(String str) {
        this.f31658a.setCatalog(str);
    }

    @Override // java.sql.Connection
    public void setClientInfo(String str, String str2) {
    }

    @Override // java.sql.Connection
    public void setHoldability(int i10) {
        this.f31658a.setHoldability(i10);
    }

    @Override // java.sql.Connection
    public void setReadOnly(boolean z10) {
        if (!A) {
            this.f31658a.setReadOnly(z10);
            return;
        }
        X(2, "setReadOnly - readOnly = " + z10);
        try {
            this.f31658a.setReadOnly(z10);
        } catch (SQLException e10) {
            if (N()) {
                Y(this.f31659b, e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Connection
    public Savepoint setSavepoint() {
        return this.f31658a.setSavepoint();
    }

    @Override // java.sql.Connection
    public void setTransactionIsolation(int i10) {
        if (!A) {
            this.f31658a.setTransactionIsolation(i10);
            return;
        }
        X(2, "setTransactionIsolation - level " + i10);
        try {
            this.f31658a.setTransactionIsolation(i10);
        } catch (SQLException e10) {
            if (N()) {
                Y(this.f31659b, e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Connection
    public void setTypeMap(Map map) {
    }

    public String u() {
        return this.f31664g.f31636n.p(this);
    }

    void u0(g gVar) {
        this.f31665h.e(gVar);
    }

    @Override // java.sql.Wrapper
    public Object unwrap(Class cls) {
        return null;
    }

    public a v() {
        return this.f31664g;
    }

    public boolean w() {
        return this.f31669l;
    }

    public d(u0 u0Var, String str, String str2, a aVar) {
        this(u0Var, -1, str, str2, aVar);
    }

    @Override // java.sql.Connection
    public Statement createStatement(int i10, int i11) {
        return i(this.f31659b);
    }

    @Override // java.sql.Connection
    public Properties getClientInfo() {
        return null;
    }

    @Override // java.sql.Connection
    public CallableStatement prepareCall(String str, int i10, int i11) {
        return prepareCall(str);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int i10) {
        return this.f31658a.prepareStatement(str, i10);
    }

    @Override // java.sql.Connection
    public void rollback(Savepoint savepoint) {
        this.f31658a.rollback(savepoint);
    }

    @Override // java.sql.Connection
    public void setClientInfo(Properties properties) {
    }

    @Override // java.sql.Connection
    public Savepoint setSavepoint(String str) {
        return this.f31658a.setSavepoint(str);
    }

    @Override // java.sql.Connection
    public Statement createStatement(int i10, int i11, int i12) {
        return this.f31658a.createStatement(i10, i11, i12);
    }

    @Override // java.sql.Connection
    public CallableStatement prepareCall(String str, int i10, int i11, int i12) {
        return this.f31658a.prepareCall(str, i10, i11, i12);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int i10, int i11) {
        return b0(str, this.f31659b, "", false);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int i10, int i11, int i12) {
        return this.f31658a.prepareStatement(str, i10, i11, i12);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int[] iArr) {
        return this.f31658a.prepareStatement(str, iArr);
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, String[] strArr) {
        return this.f31658a.prepareStatement(str, strArr);
    }
}
