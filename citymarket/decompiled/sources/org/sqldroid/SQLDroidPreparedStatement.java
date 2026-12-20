package org.sqldroid;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.common.api.Api;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.Date;
import java.sql.NClob;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class SQLDroidPreparedStatement implements PreparedStatement {

    /* renamed from: db, reason: collision with root package name */
    protected SQLiteDatabase f32484db;
    protected boolean isSelect;
    protected boolean potentialResultSet;
    protected String sql;
    protected SQLDroidConnection sqldroidConnection;
    protected SQLDroidResultSet rs = null;
    protected ContentValues cv = new ContentValues();

    /* renamed from: l, reason: collision with root package name */
    protected ArrayList<Object> f32485l = new ArrayList<>();
    protected ArrayList<ArrayList<Object>> lBatch = new ArrayList<>();
    private int updateCount = -1;

    public SQLDroidPreparedStatement(String str, SQLDroidConnection sQLDroidConnection) {
        Log.i("new SqlDRoid prepared statement from " + sQLDroidConnection);
        Log.d("new SqlDRoid prepared statement from " + sQLDroidConnection + " sql " + str);
        this.sqldroidConnection = sQLDroidConnection;
        this.f32484db = sQLDroidConnection.getDb();
        setSQL(str);
    }

    private void ensureCap(int i10) {
    }

    private Object[] makeArgListQueryObject() {
        Log.d("makeArgListQueryObject " + this.f32485l.toString());
        return this.f32485l.toArray();
    }

    private String[] makeArgListQueryString() {
        String str;
        ArrayList<Object> arrayList = this.f32485l;
        if (arrayList == null || arrayList.size() == 0) {
            return new String[0];
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<Object> it = this.f32485l.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                str = next.toString();
            } else {
                Log.w("makeArgListString with null value.");
                str = com.google.maps.android.BuildConfig.TRAVIS;
            }
            arrayList2.add(str);
        }
        Log.d("makeArgListQueryString " + arrayList2.toString());
        return (String[]) arrayList2.toArray(new String[1]);
    }

    private void setObj(int i10, Object obj) {
        int i11 = i10 - 1;
        int size = (i11 - this.f32485l.size()) + 1;
        for (int i12 = 0; i12 < size; i12++) {
            this.f32485l.add(null);
        }
        this.f32485l.set(i11, obj);
    }

    @Override // java.sql.PreparedStatement
    public void addBatch() {
        int size = this.lBatch.size();
        this.lBatch.add(null);
        this.lBatch.set(size, this.f32485l);
        clearParameters();
    }

    @Override // java.sql.Statement
    public void cancel() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public void clearBatch() {
        this.lBatch = new ArrayList<>();
    }

    @Override // java.sql.PreparedStatement
    public void clearParameters() {
        this.f32485l = new ArrayList<>();
    }

    @Override // java.sql.Statement
    public void clearWarnings() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement, java.lang.AutoCloseable
    public void close() {
        try {
            SQLDroidResultSet sQLDroidResultSet = this.rs;
            if (sQLDroidResultSet != null) {
                sQLDroidResultSet.close();
            }
        } finally {
            this.rs = null;
        }
    }

    public void closeResultSet() {
        SQLDroidResultSet sQLDroidResultSet = this.rs;
        if (sQLDroidResultSet == null || sQLDroidResultSet.isClosed()) {
            return;
        }
        if (!this.rs.isClosed()) {
            this.rs.close();
        }
        this.rs = null;
    }

    @Override // java.sql.PreparedStatement
    public boolean execute() {
        SQLDroidResultSet sQLDroidResultSet;
        Log.d("execute " + this.sql);
        this.updateCount = -1;
        closeResultSet();
        if (!this.isSelect && this.sql.toUpperCase().matches("(?m)(?s)\\s*PRAGMA.*")) {
            this.isSelect = true;
        }
        if (this.isSelect) {
            Cursor rawQuery = this.f32484db.rawQuery(this.sql, makeArgListQueryString());
            SQLDroidResultSet sQLDroidResultSet2 = new SQLDroidResultSet(rawQuery);
            this.rs = sQLDroidResultSet2;
            if (sQLDroidResultSet2.getMetaData().getColumnCount() != 0) {
                this.rs = new SQLDroidResultSet(rawQuery);
            } else if (rawQuery != null) {
                rawQuery.close();
            }
        } else {
            this.f32484db.execSQL(this.sql, makeArgListQueryObject());
            this.updateCount = this.sqldroidConnection.changedRowsCount();
        }
        return (!this.potentialResultSet || (sQLDroidResultSet = this.rs) == null || sQLDroidResultSet.getMetaData().getColumnCount() == 0) ? false : true;
    }

    @Override // java.sql.Statement
    public int[] executeBatch() {
        int[] iArr = new int[this.lBatch.size()];
        for (int i10 = 0; i10 < this.lBatch.size(); i10++) {
            this.updateCount = -1;
            iArr[i10] = -3;
            this.f32484db.execSQL(this.sql, this.lBatch.get(i10).toArray());
            int changedRowsCount = this.sqldroidConnection.changedRowsCount();
            iArr[i10] = changedRowsCount;
            this.updateCount = changedRowsCount;
        }
        return iArr;
    }

    @Override // java.sql.PreparedStatement
    public ResultSet executeQuery() {
        this.updateCount = -1;
        closeResultSet();
        Log.d("executeQuery " + this.sql);
        SQLDroidResultSet sQLDroidResultSet = new SQLDroidResultSet(this.f32484db.rawQuery(this.sql, makeArgListQueryString()));
        this.rs = sQLDroidResultSet;
        return sQLDroidResultSet;
    }

    @Override // java.sql.PreparedStatement
    public int executeUpdate() {
        execute();
        return this.updateCount;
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

    @Override // java.sql.PreparedStatement
    public ResultSetMetaData getMetaData() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.Statement
    public boolean getMoreResults() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.PreparedStatement
    public ParameterMetaData getParameterMetaData() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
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

    public String getSQL() {
        return this.sql;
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
        return false;
    }

    @Override // java.sql.Statement
    public boolean isPoolable() {
        return false;
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class<?> cls) {
        return false;
    }

    @Override // java.sql.PreparedStatement
    public void setArray(int i10, Array array) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setAsciiStream(int i10, InputStream inputStream) {
    }

    @Override // java.sql.PreparedStatement
    public void setBigDecimal(int i10, BigDecimal bigDecimal) {
        ensureCap(i10);
        setObj(i10, bigDecimal.toString());
    }

    @Override // java.sql.PreparedStatement
    public void setBinaryStream(int i10, InputStream inputStream) {
        setBinaryStream(i10, inputStream, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    @Override // java.sql.PreparedStatement
    public void setBlob(int i10, InputStream inputStream) {
    }

    @Override // java.sql.PreparedStatement
    public void setBoolean(int i10, boolean z10) {
        ensureCap(i10);
        setObj(i10, Boolean.valueOf(z10));
    }

    @Override // java.sql.PreparedStatement
    public void setByte(int i10, byte b10) {
        ensureCap(i10);
        setObj(i10, Byte.valueOf(b10));
    }

    @Override // java.sql.PreparedStatement
    public void setBytes(int i10, byte[] bArr) {
        ensureCap(i10);
        setObj(i10, bArr);
    }

    @Override // java.sql.PreparedStatement
    public void setCharacterStream(int i10, Reader reader) {
    }

    @Override // java.sql.PreparedStatement
    public void setClob(int i10, Reader reader) {
    }

    @Override // java.sql.Statement
    public void setCursorName(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setDate(int i10, Date date) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setDouble(int i10, double d10) {
        ensureCap(i10);
        setObj(i10, Double.valueOf(d10));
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

    @Override // java.sql.PreparedStatement
    public void setFloat(int i10, float f10) {
        ensureCap(i10);
        setObj(i10, Double.valueOf(f10));
    }

    @Override // java.sql.PreparedStatement
    public void setInt(int i10, int i11) {
        ensureCap(i10);
        setObj(i10, Long.valueOf(i11));
    }

    @Override // java.sql.PreparedStatement
    public void setLong(int i10, long j10) {
        ensureCap(i10);
        setObj(i10, Long.valueOf(j10));
    }

    @Override // java.sql.Statement
    public void setMaxFieldSize(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public void setMaxRows(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setNCharacterStream(int i10, Reader reader) {
    }

    @Override // java.sql.PreparedStatement
    public void setNClob(int i10, Reader reader) {
    }

    @Override // java.sql.PreparedStatement
    public void setNString(int i10, String str) {
    }

    @Override // java.sql.PreparedStatement
    public void setNull(int i10, int i11) {
        ensureCap(i10);
        setObj(i10, null);
    }

    @Override // java.sql.PreparedStatement
    public void setObject(int i10, Object obj) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public void setPoolable(boolean z10) {
    }

    @Override // java.sql.Statement
    public void setQueryTimeout(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setRef(int i10, Ref ref) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setRowId(int i10, RowId rowId) {
        throw new SQLFeatureNotSupportedException("setRowId not supported");
    }

    public void setSQL(String str) {
        this.sql = str;
        boolean matches = str.toUpperCase().matches("(?m)(?s)\\s*SELECT.*");
        this.isSelect = matches;
        this.potentialResultSet = true;
        if (matches) {
            return;
        }
        if (str.toUpperCase().matches("(?m)(?s)\\s*CREATE.*") || str.toUpperCase().matches("(?m)(?s)\\s*DROP.*")) {
            this.potentialResultSet = false;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setSQLXML(int i10, SQLXML sqlxml) {
        throw new SQLFeatureNotSupportedException("setSQLXML not supported");
    }

    @Override // java.sql.PreparedStatement
    public void setShort(int i10, short s10) {
        ensureCap(i10);
        setObj(i10, Long.valueOf(s10));
    }

    @Override // java.sql.PreparedStatement
    public void setString(int i10, String str) {
        ensureCap(i10);
        setObj(i10, str);
    }

    @Override // java.sql.PreparedStatement
    public void setTime(int i10, Time time) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setTimestamp(int i10, Timestamp timestamp) {
        ensureCap(i10);
        setObj(i10, timestamp);
    }

    @Override // java.sql.PreparedStatement
    public void setURL(int i10, URL url) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setUnicodeStream(int i10, InputStream inputStream, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Wrapper
    public <T> T unwrap(Class<T> cls) {
        return null;
    }

    @Override // java.sql.Statement
    public void addBatch(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.Statement
    public boolean execute(String str) {
        setSQL(str);
        return execute();
    }

    @Override // java.sql.Statement
    public ResultSet executeQuery(String str) {
        setSQL(str);
        return executeQuery();
    }

    @Override // java.sql.Statement
    public int executeUpdate(String str) {
        setSQL(str);
        return executeUpdate();
    }

    @Override // java.sql.Statement
    public boolean getMoreResults(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.PreparedStatement
    public void setAsciiStream(int i10, InputStream inputStream, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setBinaryStream(int i10, InputStream inputStream, int i11) {
        if (i11 < 0) {
            throw new SQLException("Invalid length " + i11);
        }
        if (inputStream == null) {
            throw new SQLException("Input Stream cannot be null");
        }
        byte[] bArr = new byte[8192];
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (i11 > 0) {
                int read = inputStream.read(bArr, 0, i11 > 8192 ? 8192 : i11);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
                i11 -= read;
            }
            setBytes(i10, byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.close();
        } catch (IOException e10) {
            throw new SQLException(e10.getMessage());
        }
    }

    @Override // java.sql.PreparedStatement
    public void setBlob(int i10, InputStream inputStream, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setCharacterStream(int i10, Reader reader, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setClob(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setDate(int i10, Date date, Calendar calendar) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setNCharacterStream(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setNClob(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setNull(int i10, int i11, String str) {
        ensureCap(i10);
        setObj(i10, null);
    }

    @Override // java.sql.PreparedStatement
    public void setObject(int i10, Object obj, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setTime(int i10, Time time, Calendar calendar) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setTimestamp(int i10, Timestamp timestamp, Calendar calendar) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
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

    @Override // java.sql.PreparedStatement
    public void setAsciiStream(int i10, InputStream inputStream, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setBinaryStream(int i10, InputStream inputStream, long j10) {
        if (j10 > 2147483647L) {
            throw new SQLException("SQLDroid does not allow input stream data greater than 2147483647");
        }
        setBinaryStream(i10, inputStream, (int) j10);
    }

    @Override // java.sql.PreparedStatement
    public void setBlob(int i10, Blob blob) {
        ensureCap(i10);
        setObj(i10, blob.getBytes(0L, (int) blob.length()));
    }

    @Override // java.sql.PreparedStatement
    public void setCharacterStream(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setClob(int i10, Clob clob) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.PreparedStatement
    public void setNClob(int i10, NClob nClob) {
        throw new SQLFeatureNotSupportedException("setNClob not supported");
    }

    @Override // java.sql.PreparedStatement
    public void setObject(int i10, Object obj, int i11, int i12) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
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
