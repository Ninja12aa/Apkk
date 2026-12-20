package n6;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.Properties;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private a f31691a;

    f() {
    }

    public boolean a(SQLException sQLException) {
        System.err.println("Message " + sQLException.getMessage());
        return sQLException.getMessage().contains("PRIMARY KEY must be unique") || (sQLException.getMessage().contains("columns") && sQLException.getMessage().contains("are not unique (code 19)")) || ((sQLException.getMessage().contains("column") && sQLException.getMessage().contains("is not unique (code 19)")) || ((sQLException.getMessage().contains("code 1555") && sQLException.getMessage().contains("UNIQUE constraint failed")) || ((sQLException.getMessage().contains("code 2067") && sQLException.getMessage().contains("UNIQUE constraint failed")) || (sQLException.getMessage().contains("code 19") && sQLException.getMessage().contains("UNIQUE constraint failed")))));
    }

    public boolean b(SQLException sQLException) {
        return sQLException.getErrorCode() == 100;
    }

    public boolean c(SQLException sQLException) {
        return sQLException.getErrorCode() == -903;
    }

    public boolean d(SQLException sQLException) {
        return sQLException.getErrorCode() == -1305 || sQLException.getErrorCode() == -1404 || sQLException.getErrorCode() == 3701 || sQLException.getErrorCode() == 4902 || sQLException.getErrorCode() == 3728 || sQLException.getErrorCode() == 3727;
    }

    public boolean e(SQLException sQLException) {
        return false;
    }

    public void f(Connection connection) {
        connection.commit();
    }

    public boolean g(SQLException sQLException) {
        return false;
    }

    public ResultSet h(PreparedStatement preparedStatement, boolean z10) {
        return preparedStatement.executeQuery();
    }

    public boolean i() {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k(SQLException sQLException) {
        return false;
    }

    public Date l() {
        return h2.g.Q2(1, 1, 1, 0, 0, 0);
    }

    public void m(d dVar) {
    }

    public boolean n(SQLException sQLException) {
        return false;
    }

    public void o(Connection connection) {
        connection.rollback();
    }

    public String p(d dVar) {
        return "";
    }

    public void q(Properties properties) {
    }

    public void r(a aVar) {
        this.f31691a = aVar;
    }

    public void s(String str) {
    }

    public void t() {
    }

    public boolean u() {
        return true;
    }

    public boolean v() {
        return false;
    }

    public boolean w() {
        return false;
    }
}
