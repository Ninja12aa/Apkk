package n6;

import com.genexus.android.websockets.WebSocketClient;
import com.medallia.digital.mobilesdk.o2;
import h2.d0;
import h2.m0;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.util.Date;
import java.util.GregorianCalendar;

/* loaded from: classes.dex */
public final class e implements m0 {

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f31684g = h2.j.f28512a;

    /* renamed from: a, reason: collision with root package name */
    private PrintWriter f31685a;

    /* renamed from: b, reason: collision with root package name */
    private int f31686b;

    /* renamed from: c, reason: collision with root package name */
    private GregorianCalendar f31687c = new GregorianCalendar();

    /* renamed from: d, reason: collision with root package name */
    private String f31688d;

    /* renamed from: e, reason: collision with root package name */
    boolean f31689e;

    /* renamed from: f, reason: collision with root package name */
    j f31690f;

    public e(j jVar) {
        this.f31686b = 0;
        this.f31688d = "";
        this.f31689e = false;
        this.f31690f = jVar;
        this.f31686b = 0;
        if (f31684g) {
            this.f31689e = jVar.f31717b;
            if (h2.c.b().f()) {
                this.f31689e = false;
            }
            if (this.f31689e) {
                this.f31688d = jVar.a();
                try {
                    Writer fileWriter = new FileWriter(this.f31688d);
                    this.f31685a = new PrintWriter(jVar.f31720e ? new BufferedWriter(fileWriter) : fileWriter);
                } catch (IOException unused) {
                    this.f31689e = false;
                }
                if (this.f31689e) {
                    this.f31685a.println("Java vendor       : " + System.getProperty("java.vendor"));
                    this.f31685a.println("Java version      : " + System.getProperty("java.version"));
                    this.f31685a.println("Generator version : 16.3.131546");
                    this.f31685a.println("Java classpath    : " + System.getProperty("java.class.path"));
                    this.f31685a.println("Operating System  : " + System.getProperty("os.name") + " " + System.getProperty("os.version") + o2.f23978c + System.getProperty("os.arch"));
                    PrintWriter printWriter = this.f31685a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Current DateTime  : ");
                    sb2.append(new Date());
                    printWriter.println(sb2.toString());
                    this.f31685a.println("");
                    d();
                }
            }
        }
    }

    static int e(Object obj) {
        return obj.hashCode();
    }

    private static String m(int i10, int i11) {
        return h2.g.E1(d0.ltrim(d0.str(i10, i11, 0)), i11, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
    }

    @Override // h2.m0
    public void a() {
        c();
    }

    public void b(int i10) {
        if (this.f31689e && i10 == this.f31690f.f31722g && this.f31685a != null) {
            System.err.println("Closing " + this.f31688d + "...");
            this.f31685a.close();
        }
    }

    public void c() {
        PrintWriter printWriter;
        if (!this.f31689e || (printWriter = this.f31685a) == null) {
            return;
        }
        printWriter.close();
        this.f31689e = false;
    }

    public void d() {
        PrintWriter printWriter;
        if (!this.f31689e || (printWriter = this.f31685a) == null) {
            return;
        }
        printWriter.flush();
    }

    public boolean f() {
        return this.f31689e;
    }

    final void g(int i10, Object obj, int i11, String str) {
        if (i10 >= this.f31690f.f31719d) {
            i(obj, i11, str);
        }
    }

    public final void h(int i10, String str) {
        if (!this.f31689e || this.f31685a == null) {
            return;
        }
        this.f31687c.setTime(new Date(System.currentTimeMillis()));
        String str2 = m(this.f31687c.get(11), 2) + ":" + m(this.f31687c.get(12), 2) + ":" + m(this.f31687c.get(13), 2) + "." + m(this.f31687c.get(14), 3);
        PrintWriter printWriter = this.f31685a;
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f31686b;
        this.f31686b = i11 + 1;
        sb2.append(d0.str(i11, 8, 0));
        sb2.append("(");
        sb2.append(i10);
        sb2.append(")(");
        sb2.append(str2);
        sb2.append(")");
        sb2.append(str);
        printWriter.println(sb2.toString());
        if (this.f31690f.f31720e) {
            return;
        }
        d();
    }

    final void i(Object obj, int i10, String str) {
        if (this.f31689e) {
            String name = obj.getClass().getName();
            h(i10, name.substring(name.lastIndexOf(46, name.length()) + 1) + o2.f23978c + obj.hashCode() + ": " + str);
        }
    }

    public void j(int i10, Exception exc, Object obj) {
        if (exc instanceof SQLException) {
            k(i10, (SQLException) exc, obj);
        }
    }

    public void k(int i10, SQLException sQLException, Object obj) {
        if (this.f31689e) {
            sQLException.printStackTrace(this.f31685a);
            while (sQLException != null) {
                h(i10, "Exception: SQLState: " + sQLException.getSQLState() + " ErrorCode: " + sQLException.getErrorCode() + " in " + obj.hashCode());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("           Message : ");
                sb2.append(sQLException.getMessage());
                h(i10, sb2.toString());
                h(i10, "           Message : " + sQLException.getMessage());
                sQLException = sQLException.getNextException();
            }
            if (this.f31690f.f31720e) {
                return;
            }
            d();
        }
    }

    void l(SQLWarning sQLWarning) {
        if (sQLWarning != null && this.f31689e && this.f31685a != null) {
            while (sQLWarning != null) {
                this.f31685a.println("Warning: SQLState: " + sQLWarning.getSQLState() + " ErrorCode: " + sQLWarning.getErrorCode());
                PrintWriter printWriter = this.f31685a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("         Message : ");
                sb2.append(sQLWarning.getMessage());
                printWriter.println(sb2.toString());
                sQLWarning = sQLWarning.getNextWarning();
            }
        }
        if (this.f31690f.f31720e) {
            return;
        }
        d();
    }
}
