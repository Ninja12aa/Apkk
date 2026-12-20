package org.sqldroid;

import android.database.Cursor;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.Statement;

/* loaded from: classes3.dex */
public class SQLDroidStatement implements Statement {

    /* renamed from: db, reason: collision with root package name */
    private SQLiteDatabase f32487db;
    private SQLDroidConnection sqldroidConnection;
    private SQLDroidResultSet rs = null;
    protected StringBuilder sqlBatch = new StringBuilder();
    private Integer maxRows = null;
    public int updateCount = -1;

    public SQLDroidStatement(SQLDroidConnection sQLDroidConnection) {
        this.sqldroidConnection = sQLDroidConnection;
        this.f32487db = sQLDroidConnection.getDb();
    }

    @Override // java.sql.Statement
    public void addBatch(String str) {
        this.sqlBatch.append(str);
    }

    @Override // java.sql.Statement
    public void cancel() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public void clearBatch() {
        this.sqlBatch = new StringBuilder();
    }

    @Override // java.sql.Statement
    public void clearWarnings() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement, java.lang.AutoCloseable
    public void close() {
        closeResultSet();
        this.sqldroidConnection = null;
        this.f32487db = null;
    }

    public void closeResultSet() {
        SQLDroidResultSet sQLDroidResultSet = this.rs;
        if (sQLDroidResultSet != null) {
            if (!sQLDroidResultSet.isClosed()) {
                this.rs.close();
            }
            this.rs = null;
        }
    }

    @Override // java.sql.Statement
    public boolean execute(String str) {
        String str2;
        this.updateCount = -1;
        closeResultSet();
        boolean matches = str.toUpperCase().matches("(?m)(?s)\\s*(SELECT|PRAGMA|EXPLAIN QUERY PLAN).*");
        SQLDroidResultSet sQLDroidResultSet = this.rs;
        if (sQLDroidResultSet != null && !sQLDroidResultSet.isClosed()) {
            this.rs.close();
        }
        if (matches) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            if (this.maxRows != null) {
                str2 = " LIMIT " + this.maxRows;
            } else {
                str2 = "";
            }
            sb2.append(str2);
            Cursor rawQuery = this.f32487db.rawQuery(sb2.toString(), new String[0]);
            this.rs = new SQLDroidResultSet(rawQuery);
            if (rawQuery.getCount() == 0) {
                return false;
            }
        } else {
            this.f32487db.execSQL(str);
            this.rs = null;
            this.updateCount = this.sqldroidConnection.changedRowsCount();
        }
        return this.rs != null;
    }

    @Override // java.sql.Statement
    public int[] executeBatch() {
        this.updateCount = -1;
        int[] iArr = {-3};
        this.f32487db.execSQL(this.sqlBatch.toString());
        int changedRowsCount = this.sqldroidConnection.changedRowsCount();
        iArr[0] = changedRowsCount;
        this.updateCount = changedRowsCount;
        return iArr;
    }

    @Override // java.sql.Statement
    public ResultSet executeQuery(String str) {
        closeResultSet();
        SQLDroidResultSet sQLDroidResultSet = new SQLDroidResultSet(this.f32487db.rawQuery(str, null));
        this.rs = sQLDroidResultSet;
        return sQLDroidResultSet;
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str) {
        closeResultSet();
        this.f32487db.execSQL(str);
        int changedRowsCount = this.sqldroidConnection.changedRowsCount();
        this.updateCount = changedRowsCount;
        return changedRowsCount;
    }

    @Override // java.sql.Statement
    public Connection getConnection() {
        return this.sqldroidConnection;
    }

    @Override // java.sql.Statement
    public int getFetchDirection() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public int getFetchSize() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public ResultSet getGeneratedKeys() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Statement
    public int getMaxFieldSize() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public int getMaxRows() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public boolean getMoreResults() {
        return getMoreResults(1);
    }

    @Override // java.sql.Statement
    public int getQueryTimeout() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public ResultSet getResultSet() {
        return this.rs;
    }

    @Override // java.sql.Statement
    public int getResultSetConcurrency() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public int getResultSetHoldability() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public int getResultSetType() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public int getUpdateCount() {
        int i10 = this.updateCount;
        if (i10 != -1) {
            this.updateCount = -1;
        }
        return i10;
    }

    @Override // java.sql.Statement
    public SQLWarning getWarnings() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Statement
    public boolean isClosed() {
        return this.sqldroidConnection == null;
    }

    @Override // java.sql.Statement
    public boolean isPoolable() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class<?> cls) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.Statement
    public void setCursorName(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public void setEscapeProcessing(boolean z10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public void setFetchDirection(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public void setFetchSize(int i10) {
    }

    @Override // java.sql.Statement
    public void setMaxFieldSize(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public void setMaxRows(int i10) {
        if (isClosed()) {
            throw new SQLException("Statement is closed.");
        }
        if (i10 >= 0) {
            this.maxRows = i10 == 0 ? null : Integer.valueOf(i10);
            return;
        }
        throw new SQLException("Max rows must be zero or positive. Got " + i10);
    }

    @Override // java.sql.Statement
    public void setPoolable(boolean z10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public void setQueryTimeout(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Wrapper
    public <T> T unwrap(Class<T> cls) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Statement
    public boolean execute(String str, int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public boolean getMoreResults(int i10) {
        closeResultSet();
        return false;
    }

    @Override // java.sql.Statement
    public boolean execute(String str, int[] iArr) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, int[] iArr) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Statement
    public boolean execute(String str, String[] strArr) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str, String[] strArr) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }
}
