package org.sqldroid;

import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.NClob;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Savepoint;
import java.sql.Statement;
import java.sql.Struct;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes3.dex */
public class SQLDroidConnection implements Connection {
    protected static int sqlThrowable = -1;
    private boolean autoCommit = true;
    private PreparedStatement changedRowsCountStatement = null;
    private PreparedStatement generatedRowIdStatement = null;
    protected String mUrl;
    private SQLiteDatabase sqlitedb;

    public SQLDroidConnection(String str, Properties properties) {
        long j10;
        this.mUrl = null;
        Log.i("new sqlite jdbc from url '" + str + "' . ");
        this.mUrl = str;
        String substring = str.substring(str.startsWith(SQLDroidDriver.XERIAL_PREFIX) ? 12 : 14);
        int indexOf = substring.indexOf(63);
        if (indexOf > 0) {
            String trim = substring.substring(substring.indexOf(61, indexOf) + 1).trim();
            try {
                j10 = Long.parseLong(trim);
            } catch (NumberFormatException e10) {
                Log.e("Error Parsing URL \"" + str + "\" Timeout String \"" + trim + "\" is not a valid long", e10);
            }
            Log.i("opening database " + substring);
            this.sqlitedb = new SQLiteDatabase(substring, j10);
        }
        j10 = 0;
        Log.i("opening database " + substring);
        this.sqlitedb = new SQLiteDatabase(substring, j10);
    }

    public static SQLException chainException(android.database.SQLException sQLException) {
        int i10 = sqlThrowable;
        if (i10 < 0 || i10 >= 9) {
            try {
                sqlThrowable = 9;
                return (SQLException) SQLException.class.getDeclaredConstructor(Throwable.class).newInstance(sQLException);
            } catch (Exception unused) {
                sqlThrowable = 1;
            }
        }
        try {
            return (SQLException) SQLDroidConnection.class.getClassLoader().loadClass("org.sqldroid.SQLDroidSQLException").getDeclaredConstructor(android.database.SQLException.class).newInstance(sQLException);
        } catch (Exception unused2) {
            return new SQLException("Unable to Chain SQLException " + sQLException.getMessage());
        }
    }

    private PreparedStatement getChangedRowsCountStatement() {
        if (this.changedRowsCountStatement == null) {
            this.changedRowsCountStatement = prepareStatement("select changes();");
        }
        return this.changedRowsCountStatement;
    }

    public int changedRowsCount() {
        int i10 = -1;
        try {
            PreparedStatement changedRowsCountStatement = getChangedRowsCountStatement();
            this.changedRowsCountStatement = changedRowsCountStatement;
            ResultSet executeQuery = changedRowsCountStatement.executeQuery();
            if (executeQuery != null && executeQuery.first()) {
                i10 = (int) executeQuery.getLong(1);
            }
            executeQuery.close();
        } catch (SQLException unused) {
        }
        return i10;
    }

    @Override // java.sql.Connection
    public void clearWarnings() {
    }

    @Override // java.sql.Connection, java.lang.AutoCloseable
    public void close() {
        SQLiteDatabase sQLiteDatabase = this.sqlitedb;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        this.sqlitedb = null;
    }

    @Override // java.sql.Connection
    public void commit() {
        if (this.autoCommit) {
            throw new SQLException("database in auto-commit mode");
        }
        Log.d("sqlite commit setTransactionSuccessful endTransaction beginTransaction");
        this.sqlitedb.setTransactionSuccessful();
        this.sqlitedb.endTransaction();
        SQLDroidBlobFileHelper.removeDeletedBlobsOnCommit();
        this.sqlitedb.beginTransaction();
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

    @Override // java.sql.Connection
    public Statement createStatement() {
        return new SQLDroidStatement(this);
    }

    @Override // java.sql.Connection
    public Struct createStruct(String str, Object[] objArr) {
        return null;
    }

    protected void finalize() {
        Log.i(" --- Finalize SQLDroid, closing db.");
        SQLiteDatabase sQLiteDatabase = this.sqlitedb;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        this.sqlitedb = null;
        super.finalize();
    }

    @Override // java.sql.Connection
    public boolean getAutoCommit() {
        return this.autoCommit;
    }

    @Override // java.sql.Connection
    public String getCatalog() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public String getClientInfo(String str) {
        return null;
    }

    public SQLiteDatabase getDb() {
        return this.sqlitedb;
    }

    public ResultSet getGeneratedRowIdResultSet() {
        if (this.generatedRowIdStatement == null) {
            this.generatedRowIdStatement = prepareStatement("select last_insert_rowid();");
        }
        return this.generatedRowIdStatement.executeQuery();
    }

    @Override // java.sql.Connection
    public int getHoldability() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.Connection
    public DatabaseMetaData getMetaData() {
        return new SQLDroidDatabaseMetaData(this);
    }

    @Override // java.sql.Connection
    public int getTransactionIsolation() {
        return 0;
    }

    @Override // java.sql.Connection
    public Map<String, Class<?>> getTypeMap() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public SQLWarning getWarnings() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public boolean isClosed() {
        return this.sqlitedb.getSqliteDatabase() == null || !this.sqlitedb.getSqliteDatabase().isOpen();
    }

    @Override // java.sql.Connection
    public boolean isReadOnly() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.Connection
    public boolean isValid(int i10) {
        return false;
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class<?> cls) {
        return false;
    }

    @Override // java.sql.Connection
    public String nativeSQL(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        this.sqlitedb.execSQL(str);
        return "SQLDroid: no return info available from sqlite";
    }

    public void onlyBeginTransaction() {
        if (this.autoCommit) {
            throw new SQLException("database in auto-commit mode");
        }
        Log.d("sqlite beginTransaction");
        this.sqlitedb.beginTransaction();
    }

    public void onlyEndTransaction() {
        if (this.autoCommit) {
            throw new SQLException("database in auto-commit mode");
        }
        Log.d("sqlite endTransaction");
        this.sqlitedb.endTransaction();
    }

    @Override // java.sql.Connection
    public CallableStatement prepareCall(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str) {
        return new SQLDroidPreparedStatement(str, this);
    }

    @Override // java.sql.Connection
    public void releaseSavepoint(Savepoint savepoint) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Connection
    public void rollback() {
        if (this.autoCommit) {
            throw new SQLException("database in auto-commit mode");
        }
        Log.d("sqlite rollback endTransaction beginTransaction");
        this.sqlitedb.endTransaction();
        SQLDroidBlobFileHelper.removeInsertedBlobsOnRollback();
        this.sqlitedb.beginTransaction();
    }

    @Override // java.sql.Connection
    public void setAutoCommit(boolean z10) {
        if (this.autoCommit == z10) {
            return;
        }
        this.autoCommit = z10;
        if (!z10) {
            Log.d("sqlite setAutoCommit beginTransaction ");
            this.sqlitedb.beginTransaction();
        } else {
            Log.d("sqlite setAutoCommit setTransactionSuccessful endTransaction");
            this.sqlitedb.setTransactionSuccessful();
            this.sqlitedb.endTransaction();
        }
    }

    @Override // java.sql.Connection
    public void setCatalog(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Connection
    public void setClientInfo(String str, String str2) {
    }

    @Override // java.sql.Connection
    public void setHoldability(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Connection
    public void setReadOnly(boolean z10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Connection
    public Savepoint setSavepoint() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public void setTransactionIsolation(int i10) {
    }

    @Override // java.sql.Connection
    public void setTypeMap(Map<String, Class<?>> map) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Wrapper
    public <T> T unwrap(Class<T> cls) {
        return null;
    }

    @Override // java.sql.Connection
    public Statement createStatement(int i10, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public Properties getClientInfo() {
        return null;
    }

    @Override // java.sql.Connection
    public CallableStatement prepareCall(String str, int i10, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public void rollback(Savepoint savepoint) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Connection
    public void setClientInfo(Properties properties) {
    }

    @Override // java.sql.Connection
    public Savepoint setSavepoint(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public Statement createStatement(int i10, int i11, int i12) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public CallableStatement prepareCall(String str, int i10, int i11, int i12) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int i10, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int i10, int i11, int i12) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, int[] iArr) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Connection
    public PreparedStatement prepareStatement(String str, String[] strArr) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }
}
