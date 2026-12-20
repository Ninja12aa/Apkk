package n6;

import com.genexus.android.websockets.WebSocketClient;
import h2.u0;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Statement;

/* loaded from: classes.dex */
public class i implements Statement {

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f31712d = h2.j.f28512a;

    /* renamed from: a, reason: collision with root package name */
    private Statement f31713a;

    /* renamed from: b, reason: collision with root package name */
    protected d f31714b;

    /* renamed from: c, reason: collision with root package name */
    protected int f31715c;

    i(Statement statement, d dVar, int i10) {
        this.f31713a = statement;
        this.f31714b = dVar;
        this.f31715c = i10;
    }

    private void r(String str) {
        if (f31712d) {
            this.f31714b.X(2, str);
        }
    }

    @Override // java.sql.Statement
    public void addBatch(String str) {
        this.f31713a.addBatch(str);
    }

    @Override // java.sql.Statement
    public void cancel() {
        if (!f31712d) {
            this.f31713a.cancel();
            return;
        }
        r("Warning: cancel");
        try {
            this.f31713a.cancel();
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public void clearBatch() {
        this.f31713a.clearBatch();
    }

    @Override // java.sql.Statement
    public void clearWarnings() {
        if (!f31712d) {
            this.f31713a.clearWarnings();
            return;
        }
        r("Warning: clearWarnings");
        try {
            this.f31713a.clearWarnings();
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement, java.lang.AutoCloseable
    public synchronized void close() {
        if (f31712d) {
            r("close stmt");
            try {
                this.f31713a.close();
            } catch (SQLException e10) {
                if (this.f31714b.N()) {
                    d dVar = this.f31714b;
                    dVar.Y(dVar.C(), e10);
                }
                throw e10;
            }
        } else {
            this.f31713a.close();
        }
    }

    @Override // java.sql.Statement
    public boolean execute(String str) {
        if (!f31712d) {
            return this.f31713a.execute(str);
        }
        r("execute - sql: " + str);
        try {
            return this.f31713a.execute(str);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public int[] executeBatch() {
        return this.f31713a.executeBatch();
    }

    @Override // java.sql.Statement
    public synchronized ResultSet executeQuery(String str) {
        h hVar;
        if (f31712d) {
            r("executeQuery - sql: " + str);
            try {
                hVar = new h(this.f31713a.executeQuery(str), this, this.f31714b, this.f31715c);
            } catch (SQLException e10) {
                if (this.f31714b.N()) {
                    d dVar = this.f31714b;
                    dVar.Y(dVar.C(), e10);
                }
                throw e10;
            }
        } else {
            hVar = new h(this.f31713a.executeQuery(str), this, this.f31714b, this.f31715c);
        }
        return hVar;
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str) {
        SQLException sQLException;
        int i10;
        Statement statement;
        try {
            if (f31712d) {
                r("executeUpdate - sql: " + str);
                statement = this.f31713a;
            } else {
                statement = this.f31713a;
            }
            i10 = statement.executeUpdate(str);
            sQLException = null;
        } catch (SQLException e10) {
            if (f31712d && this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            sQLException = e10;
            i10 = 0;
        }
        if (sQLException == null) {
            return i10;
        }
        throw sQLException;
    }

    @Override // java.sql.Statement
    public Connection getConnection() {
        return this.f31714b;
    }

    @Override // java.sql.Statement
    public int getFetchDirection() {
        return this.f31713a.getFetchDirection();
    }

    @Override // java.sql.Statement
    public int getFetchSize() {
        return this.f31713a.getFetchSize();
    }

    @Override // java.sql.Statement
    public ResultSet getGeneratedKeys() {
        return this.f31713a.getGeneratedKeys();
    }

    @Override // java.sql.Statement
    public int getMaxFieldSize() {
        if (!f31712d) {
            return this.f31713a.getMaxFieldSize();
        }
        r("Warning: getMaxFieldSize");
        try {
            return this.f31713a.getMaxFieldSize();
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public int getMaxRows() {
        if (!f31712d) {
            return this.f31713a.getMaxRows();
        }
        r("Warning: getMaxRows");
        try {
            return this.f31713a.getMaxRows();
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public boolean getMoreResults() {
        if (!f31712d) {
            return this.f31713a.getMoreResults();
        }
        r("Warning: getMoreResults");
        try {
            return this.f31713a.getMoreResults();
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public int getQueryTimeout() {
        if (!f31712d) {
            return this.f31713a.getQueryTimeout();
        }
        r("Warning: getQueryTimeout");
        try {
            return this.f31713a.getQueryTimeout();
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public ResultSet getResultSet() {
        if (!f31712d) {
            return new h(this.f31713a.getResultSet(), this, this.f31714b, this.f31715c);
        }
        r("Warning: getResultSet");
        try {
            return new h(this.f31713a.getResultSet(), this, this.f31714b, this.f31715c);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public int getResultSetConcurrency() {
        return this.f31713a.getResultSetConcurrency();
    }

    @Override // java.sql.Statement
    public int getResultSetHoldability() {
        return this.f31713a.getResultSetHoldability();
    }

    @Override // java.sql.Statement
    public int getResultSetType() {
        return this.f31713a.getResultSetType();
    }

    @Override // java.sql.Statement
    public int getUpdateCount() {
        if (!f31712d) {
            return this.f31713a.getUpdateCount();
        }
        r("Warning: getUpdateCount");
        try {
            return this.f31713a.getUpdateCount();
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public SQLWarning getWarnings() {
        if (!f31712d) {
            return this.f31713a.getWarnings();
        }
        r("getWarnings");
        try {
            return this.f31713a.getWarnings();
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public boolean isClosed() {
        return true;
    }

    @Override // java.sql.Statement
    public boolean isPoolable() {
        return true;
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class cls) {
        return true;
    }

    @Override // java.sql.Statement
    public void setCursorName(String str) {
        if (!f31712d) {
            this.f31713a.setCursorName(str);
            return;
        }
        r("Warning: setCursorName - name:" + str);
        try {
            this.f31713a.setCursorName(str);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public void setEscapeProcessing(boolean z10) {
        if (!f31712d) {
            this.f31713a.setEscapeProcessing(z10);
            return;
        }
        r("Warning: setEscapeProcessing - enable: " + z10);
        try {
            this.f31713a.setEscapeProcessing(z10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public void setFetchDirection(int i10) {
        this.f31713a.setFetchDirection(i10);
    }

    @Override // java.sql.Statement
    public void setFetchSize(int i10) {
        try {
            if (u0.m().r().a("DontSetFetchSize", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED).equals(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED)) {
                this.f31713a.setFetchSize(i10);
            }
        } catch (AbstractMethodError unused) {
        }
    }

    @Override // java.sql.Statement
    public void setMaxFieldSize(int i10) {
        if (!f31712d) {
            this.f31713a.setMaxFieldSize(i10);
            return;
        }
        r("Warning: setMaxFieldSize - max: " + i10);
        try {
            this.f31713a.setMaxFieldSize(i10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public void setMaxRows(int i10) {
        if (!f31712d) {
            this.f31713a.setMaxRows(i10);
            return;
        }
        r("Warning: setMaxRows - max:" + i10);
        try {
            this.f31713a.setMaxRows(i10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Statement
    public void setPoolable(boolean z10) {
    }

    @Override // java.sql.Statement
    public void setQueryTimeout(int i10) {
        if (!f31712d) {
            this.f31713a.setQueryTimeout(i10);
            return;
        }
        r("Warning: setQueryTimeout - seconds:" + i10);
        try {
            this.f31713a.setQueryTimeout(i10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.Wrapper
    public Object unwrap(Class cls) {
        return null;
    }

    @Override // java.sql.Statement
    public boolean execute(String str, int i10) {
        return this.f31713a.execute(str, i10);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, int i10) {
        return this.f31713a.executeUpdate(str, i10);
    }

    @Override // java.sql.Statement
    public boolean getMoreResults(int i10) {
        return this.f31713a.getMoreResults(i10);
    }

    @Override // java.sql.Statement
    public boolean execute(String str, int[] iArr) {
        return this.f31713a.execute(str, iArr);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, int[] iArr) {
        return this.f31713a.executeUpdate(str, iArr);
    }

    @Override // java.sql.Statement
    public boolean execute(String str, String[] strArr) {
        return this.f31713a.execute(str, strArr);
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, String[] strArr) {
        return this.f31713a.executeUpdate(str, strArr);
    }
}
