package m6;

import java.sql.SQLException;

/* loaded from: classes.dex */
public class w extends b {

    /* renamed from: g, reason: collision with root package name */
    protected boolean f31162g;

    public w(String str, String str2, int i10) {
        super(str, str2, i10);
        this.f31162g = false;
    }

    @Override // m6.b
    void f(k6.b bVar, k6.a aVar) {
        try {
            this.f31162g = false;
            if (this.f31106f.executeUpdate() > 0) {
                this.f31101a = 0;
            } else {
                this.f31101a = 101;
            }
            if (h2.c.b().c()) {
                l6.v.f30554b.m(this.f31102b);
            }
        } catch (SQLException e10) {
            try {
                if ((this.f31105e & 64) > 0) {
                    v.b(bVar, "ROLLBACK TO SAVEPOINT gxupdate");
                }
            } catch (Exception e11) {
                System.err.println("ROLLBACK TO SAVEPOINT error " + e11.getMessage());
                e11.printStackTrace();
            }
            throw e10;
        }
    }

    @Override // m6.b
    byte[] g(int i10, k6.b bVar, k6.a aVar, Object[] objArr) {
        this.f31106f = v.c(bVar, this.f31102b, this.f31103c, false);
        return null;
    }

    public boolean h() {
        return this.f31162g;
    }
}
