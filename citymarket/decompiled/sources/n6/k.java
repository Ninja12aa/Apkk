package n6;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;

/* loaded from: classes.dex */
public class k {

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f31726f = h2.j.f28512a;

    /* renamed from: a, reason: collision with root package name */
    private HashMap f31727a;

    /* renamed from: b, reason: collision with root package name */
    private b f31728b;

    /* renamed from: c, reason: collision with root package name */
    private d f31729c;

    /* renamed from: d, reason: collision with root package name */
    private int f31730d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f31731e;

    k(int i10, d dVar) {
        this.f31728b = new b(i10, dVar);
        this.f31727a = new HashMap(i10);
        this.f31729c = dVar;
        this.f31730d = i10;
        this.f31731e = i10 == -1;
        if (f31726f) {
            dVar.X(1, "Creating Java 2 statement cache: Maximum size " + i10);
        }
    }

    private g a(int i10, String str, String str2, boolean z10, boolean z11) {
        g gVar = (g) (z11 ? this.f31729c.prepareCall(str2) : this.f31729c.b0(str2, i10, str, z10));
        if (f31726f) {
            this.f31729c.X(1, "Preparing new cursor " + str + " free " + this.f31728b.h() + " used " + this.f31727a.size() + " - " + str2);
        }
        return gVar;
    }

    public synchronized void b() {
        if (f31726f) {
            this.f31729c.X(1, "Dropping all cursors. Used :" + this.f31727a.size() + " free " + this.f31728b.h());
        }
        try {
            for (g gVar : this.f31727a.keySet()) {
                gVar.close();
                if (f31726f) {
                    this.f31729c.X(1, "Dropping used cursor " + gVar.v());
                }
            }
            this.f31728b.b();
        } catch (SQLException e10) {
            if (f31726f) {
                this.f31729c.X(1, "Can't drop cursors");
                this.f31729c.Y(-1, e10);
            }
        }
        this.f31727a.clear();
    }

    public synchronized void c(g gVar) {
        if (gVar == null) {
            return;
        }
        try {
            gVar.close();
        } catch (SQLException unused) {
        }
        this.f31727a.remove(gVar);
        this.f31728b.f(gVar);
    }

    public synchronized PreparedStatement d(int i10, String str, String str2, boolean z10, boolean z11, boolean z12) {
        g c10;
        if (i10 != -1) {
            try {
                if (!str.equals("_ConnectionID_")) {
                    m6.d.l().o(i10).i(str + " " + str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c10 = z12 ? this.f31728b.c(str) : this.f31728b.c(str2);
        if (c10 == null) {
            if (!this.f31731e && this.f31728b.h() + this.f31727a.size() >= this.f31730d) {
                if (this.f31728b.h() == 0) {
                    this.f31730d++;
                    if (f31726f) {
                        this.f31729c.X(1, "Expanding prepared statement pool to " + this.f31730d);
                    }
                } else {
                    this.f31728b.g();
                }
            }
            c10 = a(i10, str, str2, z10, z11);
        } else if (f31726f) {
            this.f31729c.X(1, "Reusing cursor " + str + " free " + this.f31728b.h() + " used " + this.f31727a.size() + " - " + str2);
        }
        this.f31727a.put(c10, null);
        c10.G(i10);
        return c10;
    }

    public synchronized void e(g gVar) {
        if (gVar != null) {
            try {
                this.f31727a.remove(gVar);
                this.f31728b.a(gVar);
            } finally {
            }
        }
    }
}
