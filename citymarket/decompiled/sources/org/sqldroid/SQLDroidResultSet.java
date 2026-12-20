package org.sqldroid;

import android.database.Cursor;
import android.database.SQLException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Date;
import java.sql.NClob;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;

/* loaded from: classes3.dex */
public class SQLDroidResultSet implements ResultSet {

    /* renamed from: c, reason: collision with root package name */
    private final Cursor f32486c;
    private int lastColumnRead;

    public SQLDroidResultSet(Cursor cursor) {
        this.f32486c = cursor;
    }

    private int ci(int i10) {
        return i10 - 1;
    }

    @Override // java.sql.ResultSet
    public boolean absolute(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSet
    public void afterLast() {
        try {
            this.f32486c.moveToLast();
            this.f32486c.moveToNext();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public void beforeFirst() {
        try {
            this.f32486c.moveToFirst();
            this.f32486c.moveToPrevious();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public void cancelRowUpdates() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void clearWarnings() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet, java.lang.AutoCloseable
    public void close() {
        try {
            Cursor cursor = this.f32486c;
            if (cursor != null) {
                cursor.close();
            }
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public void deleteRow() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public int findColumn(String str) {
        try {
            return this.f32486c.getColumnIndex(str);
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public boolean first() {
        try {
            return this.f32486c.moveToFirst();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Array getArray(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public InputStream getAsciiStream(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(int i10) {
        try {
            this.lastColumnRead = i10;
            return new BigDecimal(this.f32486c.getDouble(ci(i10)));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public InputStream getBinaryStream(int i10) {
        try {
            return getBlob(i10).getBinaryStream();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Blob getBlob(int i10) {
        try {
            this.lastColumnRead = i10;
            return new SQLDroidBlob(this.f32486c.getBlob(ci(i10)));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public boolean getBoolean(int i10) {
        try {
            this.lastColumnRead = i10;
            return this.f32486c.getInt(ci(i10)) != 0;
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public byte getByte(int i10) {
        try {
            this.lastColumnRead = i10;
            return (byte) this.f32486c.getShort(ci(i10));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public byte[] getBytes(int i10) {
        try {
            this.lastColumnRead = i10;
            return this.f32486c.getBlob(ci(i10));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Reader getCharacterStream(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Clob getClob(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public int getConcurrency() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.ResultSet
    public String getCursorName() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Date getDate(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public double getDouble(int i10) {
        try {
            this.lastColumnRead = i10;
            return this.f32486c.getDouble(ci(i10));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public int getFetchDirection() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.ResultSet
    public int getFetchSize() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.ResultSet
    public float getFloat(int i10) {
        try {
            this.lastColumnRead = i10;
            return this.f32486c.getFloat(ci(i10));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public int getHoldability() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.ResultSet
    public int getInt(int i10) {
        try {
            this.lastColumnRead = i10;
            return this.f32486c.getInt(ci(i10));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public long getLong(int i10) {
        try {
            this.lastColumnRead = i10;
            return this.f32486c.getLong(ci(i10));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public ResultSetMetaData getMetaData() {
        return new SQLDroidResultSetMetaData(this.f32486c);
    }

    @Override // java.sql.ResultSet
    public Reader getNCharacterStream(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public NClob getNClob(int i10) {
        throw new SQLFeatureNotSupportedException("getNClob not supported");
    }

    @Override // java.sql.ResultSet
    public String getNString(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Object getObject(int i10) {
        return getString(i10);
    }

    @Override // java.sql.ResultSet
    public Ref getRef(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public int getRow() {
        try {
            return this.f32486c.getPosition() + 1;
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public RowId getRowId(int i10) {
        throw new SQLFeatureNotSupportedException("getRowId not supported");
    }

    @Override // java.sql.ResultSet
    public SQLXML getSQLXML(int i10) {
        throw new SQLFeatureNotSupportedException("getSQLXML not supported");
    }

    @Override // java.sql.ResultSet
    public short getShort(int i10) {
        try {
            this.lastColumnRead = i10;
            return this.f32486c.getShort(ci(i10));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Statement getStatement() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public String getString(int i10) {
        try {
            this.lastColumnRead = i10;
            return this.f32486c.getString(ci(i10));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Time getTime(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(int i10) {
        try {
            int columnType = getMetaData().getColumnType(i10);
            if (columnType == -5 || columnType == 4) {
                return new Timestamp(getLong(i10));
            }
            if (columnType == 91) {
                return new Timestamp(getDate(i10).getTime());
            }
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
                String string = getString(i10);
                if (string != null) {
                    return new Timestamp(simpleDateFormat.parse(string).getTime());
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public int getType() {
        return 1005;
    }

    @Override // java.sql.ResultSet
    public URL getURL(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public InputStream getUnicodeStream(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public SQLWarning getWarnings() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public void insertRow() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public boolean isAfterLast() {
        try {
            return this.f32486c.isAfterLast();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public boolean isBeforeFirst() {
        try {
            return this.f32486c.isBeforeFirst();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public boolean isClosed() {
        return this.f32486c.isClosed();
    }

    @Override // java.sql.ResultSet
    public boolean isFirst() {
        try {
            return this.f32486c.isFirst();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public boolean isLast() {
        try {
            return this.f32486c.isLast();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class<?> cls) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSet
    public boolean last() {
        try {
            return this.f32486c.moveToLast();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public void moveToCurrentRow() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void moveToInsertRow() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public boolean next() {
        try {
            return this.f32486c.moveToNext();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public boolean previous() {
        try {
            return this.f32486c.moveToPrevious();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public void refreshRow() {
        try {
            this.f32486c.requery();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public boolean relative(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSet
    public boolean rowDeleted() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSet
    public boolean rowInserted() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSet
    public boolean rowUpdated() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSet
    public void setFetchDirection(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void setFetchSize(int i10) {
    }

    @Override // java.sql.Wrapper
    public <T> T unwrap(Class<T> cls) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public void updateArray(int i10, Array array) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(int i10, InputStream inputStream) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBigDecimal(int i10, BigDecimal bigDecimal) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(int i10, InputStream inputStream) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBlob(int i10, InputStream inputStream) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBoolean(int i10, boolean z10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateByte(int i10, byte b10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBytes(int i10, byte[] bArr) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(int i10, Reader reader) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateClob(int i10, Reader reader) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateDate(int i10, Date date) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateDouble(int i10, double d10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateFloat(int i10, float f10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateInt(int i10, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateLong(int i10, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(int i10, Reader reader) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateNClob(int i10, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateNString(int i10, String str) {
    }

    @Override // java.sql.ResultSet
    public void updateNull(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateObject(int i10, Object obj) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateRef(int i10, Ref ref) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateRow() {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateRowId(int i10, RowId rowId) {
        throw new SQLFeatureNotSupportedException("updateRowId not supported");
    }

    @Override // java.sql.ResultSet
    public void updateSQLXML(int i10, SQLXML sqlxml) {
        throw new SQLFeatureNotSupportedException("updateSQLXML not supported");
    }

    @Override // java.sql.ResultSet
    public void updateShort(int i10, short s10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateString(int i10, String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateTime(int i10, Time time) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateTimestamp(int i10, Timestamp timestamp) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public boolean wasNull() {
        try {
            return this.f32486c.isNull(ci(this.lastColumnRead));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Array getArray(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public InputStream getAsciiStream(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(int i10, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public InputStream getBinaryStream(String str) {
        try {
            return getBlob(str).getBinaryStream();
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Blob getBlob(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return new SQLDroidBlob(this.f32486c.getBlob(columnIndex));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public boolean getBoolean(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return this.f32486c.getInt(columnIndex) != 0;
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public byte getByte(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return (byte) this.f32486c.getShort(columnIndex);
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public byte[] getBytes(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return this.f32486c.getBlob(columnIndex);
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Reader getCharacterStream(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Clob getClob(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Date getDate(int i10, Calendar calendar) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public double getDouble(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return this.f32486c.getDouble(columnIndex);
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public float getFloat(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return this.f32486c.getFloat(columnIndex);
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public int getInt(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return this.f32486c.getInt(columnIndex);
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public long getLong(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return this.f32486c.getLong(columnIndex);
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Reader getNCharacterStream(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public NClob getNClob(String str) {
        return getNClob(findColumn(str));
    }

    @Override // java.sql.ResultSet
    public String getNString(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Object getObject(int i10, Map<String, Class<?>> map) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Ref getRef(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public RowId getRowId(String str) {
        return getRowId(findColumn(str));
    }

    @Override // java.sql.ResultSet
    public SQLXML getSQLXML(String str) {
        return getSQLXML(findColumn(str));
    }

    @Override // java.sql.ResultSet
    public short getShort(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return this.f32486c.getShort(columnIndex);
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public String getString(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return this.f32486c.getString(columnIndex);
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Time getTime(int i10, Calendar calendar) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(int i10, Calendar calendar) {
        System.err.println(" ********************* not implemented correctly - Calendar is ignored. @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return getTimestamp(i10);
    }

    @Override // java.sql.ResultSet
    public URL getURL(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public InputStream getUnicodeStream(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public void updateArray(String str, Array array) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(int i10, InputStream inputStream, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBigDecimal(String str, BigDecimal bigDecimal) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(int i10, InputStream inputStream, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBlob(int i10, InputStream inputStream, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBoolean(String str, boolean z10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateByte(String str, byte b10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBytes(String str, byte[] bArr) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(int i10, Reader reader, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateClob(int i10, Reader reader, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateDate(String str, Date date) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateDouble(String str, double d10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateFloat(String str, float f10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateInt(String str, int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateLong(String str, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateNClob(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateNString(String str, String str2) {
    }

    @Override // java.sql.ResultSet
    public void updateNull(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateObject(int i10, Object obj, int i11) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateRef(String str, Ref ref) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateRowId(String str, RowId rowId) {
        throw new SQLFeatureNotSupportedException("updateRowId not supported");
    }

    @Override // java.sql.ResultSet
    public void updateSQLXML(String str, SQLXML sqlxml) {
        throw new SQLFeatureNotSupportedException("updateSQLXML not supported");
    }

    @Override // java.sql.ResultSet
    public void updateShort(String str, short s10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateString(String str, String str2) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateTime(String str, Time time) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateTimestamp(String str, Timestamp timestamp) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(String str) {
        try {
            int columnIndex = this.f32486c.getColumnIndex(str);
            this.lastColumnRead = columnIndex;
            return new BigDecimal(this.f32486c.getDouble(columnIndex));
        } catch (SQLException e10) {
            throw SQLDroidConnection.chainException(e10);
        }
    }

    @Override // java.sql.ResultSet
    public Date getDate(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Object getObject(String str) {
        return getString(str);
    }

    @Override // java.sql.ResultSet
    public Time getTime(String str) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(String str) {
        return getTimestamp(findColumn(str) + 1);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(int i10, InputStream inputStream, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(int i10, InputStream inputStream, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBlob(int i10, Blob blob) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(int i10, Reader reader, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateClob(int i10, Clob clob) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(String str, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateNClob(int i10, NClob nClob) {
        throw new SQLFeatureNotSupportedException("updateNClob not supported");
    }

    @Override // java.sql.ResultSet
    public void updateObject(String str, Object obj) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(String str, int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Date getDate(String str, Calendar calendar) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Object getObject(String str, Map<String, Class<?>> map) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Time getTime(String str, Calendar calendar) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(String str, Calendar calendar) {
        System.err.println(" ********************* not implemented correctly - Calendar is ignored. @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return getTimestamp(str);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(String str, InputStream inputStream) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(String str, InputStream inputStream) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBlob(String str, InputStream inputStream) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(String str, Reader reader) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateClob(String str, Reader reader) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(String str, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateNClob(String str, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateObject(String str, Object obj, int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(String str, InputStream inputStream, int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(String str, InputStream inputStream, int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBlob(String str, InputStream inputStream, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(String str, Reader reader, int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateClob(String str, Reader reader, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateNClob(String str, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(String str, InputStream inputStream, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(String str, InputStream inputStream, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateBlob(String str, Blob blob) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(String str, Reader reader, long j10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateClob(String str, Clob clob) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
    }

    @Override // java.sql.ResultSet
    public void updateNClob(String str, NClob nClob) {
        throw new SQLFeatureNotSupportedException("updateNClob not supported");
    }
}
