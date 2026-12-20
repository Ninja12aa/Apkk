package n6;

import h2.w0;
import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URI;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.NClob;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLWarning;
import java.sql.SQLXML;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import m6.o;

/* loaded from: classes.dex */
public final class h implements ResultSet, o {

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f31704g = h2.j.f28512a;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f31705h = false;

    /* renamed from: a, reason: collision with root package name */
    private ResultSet f31706a;

    /* renamed from: b, reason: collision with root package name */
    private Statement f31707b;

    /* renamed from: c, reason: collision with root package name */
    d f31708c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f31709d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f31710e;

    /* renamed from: f, reason: collision with root package name */
    private long f31711f;

    public h(ResultSet resultSet, Statement statement, d dVar, int i10) {
        this.f31706a = resultSet;
        this.f31707b = statement;
        this.f31708c = dVar;
        this.f31710e = i10;
    }

    public static String a(String str) {
        int i10;
        if (str == null) {
            return str;
        }
        if (!str.startsWith("./") && !str.startsWith("gxblobdata://")) {
            return str;
        }
        String s10 = w0.u().s();
        if (!str.startsWith("gxblobdata://")) {
            i10 = str.startsWith("./") ? 2 : 13;
            URI uri = new File(s10 + str).toURI();
            return (uri.getAuthority() == null || uri.toString().startsWith("file://")) ? uri.toString() : uri.toString().replace("file:/", "file:///");
        }
        str = str.substring(i10);
        URI uri2 = new File(s10 + str).toURI();
        if (uri2.getAuthority() == null) {
        }
    }

    private void d(int i10, String str) {
        if (f31704g) {
            this.f31708c.V(i10, this, str);
        }
    }

    @Override // java.sql.ResultSet
    public boolean absolute(int i10) {
        return this.f31706a.absolute(i10);
    }

    @Override // java.sql.ResultSet
    public void afterLast() {
        this.f31706a.afterLast();
    }

    @Override // m6.o
    public UUID b(int i10) {
        UUID fromString;
        String string = this.f31706a.getString(i10);
        if (!f31704g) {
            return (string == null || this.f31706a.wasNull()) ? UUID.fromString("00000000-0000-0000-0000-000000000000") : UUID.fromString(string);
        }
        d(0, "getGUID - index : " + i10);
        if (string != null) {
            try {
                if (!this.f31706a.wasNull()) {
                    fromString = UUID.fromString(string);
                    d(0, "getGUID - value : " + fromString.toString());
                    return fromString;
                }
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        }
        fromString = UUID.fromString("00000000-0000-0000-0000-000000000000");
        d(0, "getGUID - value : " + fromString.toString());
        return fromString;
    }

    @Override // java.sql.ResultSet
    public void beforeFirst() {
        this.f31706a.beforeFirst();
    }

    public Date c(int i10, boolean z10) {
        Date D1;
        Date date;
        if (f31704g) {
            d(0, "getGXDateTime - index : " + i10);
            try {
                Timestamp timestamp = this.f31706a.getTimestamp(i10);
                if (!this.f31706a.wasNull() && !this.f31708c.P(timestamp)) {
                    D1 = this.f31708c.O(timestamp) ? h2.g.T1(timestamp) : z10 ? new Date(timestamp.getTime()) : h2.g.U1(new Date(timestamp.getTime()));
                    d(0, "getGXDateTime - value2 : " + D1);
                }
                D1 = h2.g.D1();
                d(0, "getGXDateTime - value2 : " + D1);
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            Timestamp timestamp2 = this.f31706a.getTimestamp(i10);
            if (this.f31706a.wasNull() || this.f31708c.P(timestamp2)) {
                D1 = h2.g.D1();
            } else if (this.f31708c.O(timestamp2)) {
                D1 = h2.g.T1(timestamp2);
            } else {
                long time = timestamp2.getTime();
                if (z10) {
                    date = new Date(time);
                    D1 = date;
                } else {
                    date = new Date(time);
                    D1 = h2.g.U1(date);
                }
            }
        }
        this.f31711f += 8;
        return this.f31708c.p().b(D1, z10);
    }

    @Override // java.sql.ResultSet
    public void cancelRowUpdates() {
        this.f31706a.cancelRowUpdates();
    }

    @Override // java.sql.ResultSet
    public void clearWarnings() {
        if (f31704g) {
            d(0, "Warning: clearWarnings");
        }
        this.f31706a.clearWarnings();
    }

    @Override // java.sql.ResultSet, java.lang.AutoCloseable
    public void close() {
        ResultSet resultSet;
        if (this.f31709d) {
            return;
        }
        this.f31709d = true;
        try {
            if (f31704g) {
                d(0, "close");
                resultSet = this.f31706a;
            } else {
                resultSet = this.f31706a;
            }
            resultSet.close();
            e = null;
        } catch (SQLException e10) {
            e = e10;
        }
        this.f31706a = null;
        try {
            this.f31708c.u0((g) this.f31707b);
        } catch (Throwable th) {
            System.err.println("e " + th.getMessage());
        }
        if (e != null) {
            throw e;
        }
    }

    @Override // java.sql.ResultSet
    public void deleteRow() {
        this.f31706a.deleteRow();
    }

    @Override // m6.o
    public String f(int i10, int i11) {
        String R1;
        if (f31704g) {
            d(0, "getString - index : " + i10 + " length : " + i11);
            try {
                R1 = this.f31706a.wasNull() ? h2.g.R1(" ", i11) : h2.g.F1(this.f31706a.getString(i10), i11, " ");
                d(0, "getString - value : " + R1);
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            R1 = this.f31706a.wasNull() ? h2.g.R1(" ", i11) : h2.g.F1(this.f31706a.getString(i10), i11, " ");
        }
        this.f31711f += R1.length();
        return R1;
    }

    @Override // java.sql.ResultSet
    public int findColumn(String str) {
        if (f31704g) {
            d(0, "Warning: findColumn");
        }
        return this.f31706a.findColumn(str);
    }

    @Override // java.sql.ResultSet
    public boolean first() {
        return this.f31706a.first();
    }

    @Override // m6.o
    public String g(int i10) {
        String str = "";
        if (f31704g) {
            d(0, "getVarchar - index : " + i10);
            try {
                String string = this.f31706a.getString(i10);
                if (!this.f31706a.wasNull()) {
                    str = string;
                }
                d(0, "getString - value : " + str);
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            String string2 = this.f31706a.getString(i10);
            if (!this.f31706a.wasNull()) {
                str = string2;
            }
        }
        this.f31711f += str.length();
        return str;
    }

    @Override // java.sql.ResultSet
    public Array getArray(int i10) {
        return this.f31706a.getArray(i10);
    }

    @Override // java.sql.ResultSet
    public InputStream getAsciiStream(int i10) {
        if (f31704g) {
            d(0, "Warning: getAsciiStream");
        }
        return this.f31706a.getAsciiStream(i10);
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(int i10) {
        return this.f31706a.getBigDecimal(i10);
    }

    @Override // java.sql.ResultSet
    public InputStream getBinaryStream(int i10) {
        if (f31704g) {
            d(0, "Warning: getBinaryStream");
        }
        return this.f31706a.getBinaryStream(i10);
    }

    @Override // java.sql.ResultSet
    public Blob getBlob(int i10) {
        return this.f31706a.getBlob(i10);
    }

    @Override // java.sql.ResultSet
    public boolean getBoolean(int i10) {
        if (f31704g) {
            d(0, "Warning: getBoolean");
        }
        return this.f31706a.getBoolean(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r6.f31706a.wasNull() != false) goto L17;
     */
    @Override // java.sql.ResultSet, m6.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte getByte(int i10) {
        byte b10;
        byte b11 = 0;
        if (f31704g) {
            d(0, "getByte - index : " + i10);
            try {
                b10 = (byte) this.f31706a.getInt(i10);
                if (this.f31706a.wasNull()) {
                    b10 = 0;
                }
                d(0, "getByte - value : " + ((int) b10));
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            b10 = (byte) this.f31706a.getInt(i10);
        }
        b11 = b10;
        this.f31711f++;
        return b11;
    }

    @Override // java.sql.ResultSet
    public byte[] getBytes(int i10) {
        if (f31704g) {
            d(0, "Warning: getBytes");
        }
        return this.f31706a.getBytes(i10);
    }

    @Override // java.sql.ResultSet
    public Reader getCharacterStream(int i10) {
        return this.f31706a.getCharacterStream(i10);
    }

    @Override // java.sql.ResultSet
    public Clob getClob(int i10) {
        return this.f31706a.getClob(i10);
    }

    @Override // java.sql.ResultSet
    public int getConcurrency() {
        return this.f31706a.getConcurrency();
    }

    @Override // java.sql.ResultSet
    public String getCursorName() {
        if (f31704g) {
            d(0, "Warning: getCursorName");
        }
        return this.f31706a.getCursorName();
    }

    @Override // java.sql.ResultSet
    public java.sql.Date getDate(int i10) {
        if (f31704g) {
            d(0, "Warning: getDate");
        }
        return this.f31706a.getDate(i10);
    }

    @Override // java.sql.ResultSet
    public double getDouble(int i10) {
        double d10 = 0.0d;
        if (f31704g) {
            d(0, "getDouble - index : " + i10);
            try {
                double d11 = this.f31706a.getDouble(i10);
                if (!this.f31706a.wasNull()) {
                    d10 = d11;
                }
                d(0, "getDouble - value : " + d10);
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            double d12 = this.f31706a.getDouble(i10);
            if (!this.f31706a.wasNull()) {
                d10 = d12;
            }
        }
        this.f31711f += 8;
        return d10;
    }

    @Override // java.sql.ResultSet
    public int getFetchDirection() {
        return this.f31706a.getFetchDirection();
    }

    @Override // java.sql.ResultSet
    public int getFetchSize() {
        return this.f31706a.getFetchSize();
    }

    @Override // java.sql.ResultSet
    public float getFloat(int i10) {
        float f10 = 0.0f;
        if (f31704g) {
            d(0, "getFloat - index : " + i10);
            try {
                float f11 = this.f31706a.getFloat(i10);
                if (!this.f31706a.wasNull()) {
                    f10 = f11;
                }
                d(0, "getFloat - value : " + f10);
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            float f12 = this.f31706a.getFloat(i10);
            if (!this.f31706a.wasNull()) {
                f10 = f12;
            }
        }
        this.f31711f += 4;
        return f10;
    }

    @Override // java.sql.ResultSet
    public int getHoldability() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r6.f31706a.wasNull() != false) goto L17;
     */
    @Override // java.sql.ResultSet, m6.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getInt(int i10) {
        int i11;
        int i12 = 0;
        if (f31704g) {
            d(0, "getInt - index : " + i10);
            try {
                i11 = this.f31706a.getInt(i10);
                if (this.f31706a.wasNull()) {
                    i11 = 0;
                }
                d(0, "getInt - value : " + i11);
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            i11 = this.f31706a.getInt(i10);
        }
        i12 = i11;
        this.f31711f += 4;
        return i12;
    }

    @Override // java.sql.ResultSet
    public long getLong(int i10) {
        long j10 = 0;
        if (f31704g) {
            d(0, "getLong - index : " + i10);
            try {
                long j11 = this.f31706a.getLong(i10);
                if (!this.f31706a.wasNull()) {
                    j10 = j11;
                }
                d(0, "getLong - value : " + j10);
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            long j12 = this.f31706a.getLong(i10);
            if (!this.f31706a.wasNull()) {
                j10 = j12;
            }
        }
        this.f31711f += 8;
        return j10;
    }

    @Override // java.sql.ResultSet
    public ResultSetMetaData getMetaData() {
        if (f31704g) {
            d(0, "Warning: getMetaData");
        }
        return this.f31706a.getMetaData();
    }

    @Override // java.sql.ResultSet
    public Reader getNCharacterStream(int i10) {
        return null;
    }

    @Override // java.sql.ResultSet
    public NClob getNClob(int i10) {
        return null;
    }

    @Override // java.sql.ResultSet
    public String getNString(int i10) {
        return null;
    }

    @Override // java.sql.ResultSet
    public Object getObject(int i10) {
        if (f31704g) {
            d(0, "Warning: getObject");
        }
        return this.f31706a.getObject(i10);
    }

    @Override // java.sql.ResultSet
    public Ref getRef(int i10) {
        return this.f31706a.getRef(i10);
    }

    @Override // java.sql.ResultSet
    public int getRow() {
        return this.f31706a.getRow();
    }

    @Override // java.sql.ResultSet
    public RowId getRowId(int i10) {
        return null;
    }

    @Override // java.sql.ResultSet
    public SQLXML getSQLXML(int i10) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r6.f31706a.wasNull() != false) goto L17;
     */
    @Override // java.sql.ResultSet, m6.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public short getShort(int i10) {
        short s10;
        short s11 = 0;
        if (f31704g) {
            d(0, "getShort - index : " + i10);
            try {
                s10 = this.f31706a.getShort(i10);
                if (this.f31706a.wasNull()) {
                    s10 = 0;
                }
                d(0, "getShort - value : " + ((int) s10));
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            s10 = this.f31706a.getShort(i10);
        }
        s11 = s10;
        this.f31711f += 2;
        return s11;
    }

    @Override // java.sql.ResultSet
    public Statement getStatement() {
        return this.f31706a.getStatement();
    }

    @Override // java.sql.ResultSet
    public String getString(int i10) {
        if (f31704g) {
            d(0, "Warning: getString");
        }
        return this.f31706a.getString(i10);
    }

    @Override // java.sql.ResultSet
    public Time getTime(int i10) {
        if (f31704g) {
            d(0, "Warning: getTime");
        }
        return this.f31706a.getTime(i10);
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(int i10) {
        if (f31704g) {
            d(0, "Warning: getTimestamp");
        }
        return this.f31706a.getTimestamp(i10);
    }

    @Override // java.sql.ResultSet
    public int getType() {
        return this.f31706a.getType();
    }

    @Override // java.sql.ResultSet
    public URL getURL(int i10) {
        return this.f31706a.getURL(i10);
    }

    @Override // java.sql.ResultSet
    public InputStream getUnicodeStream(int i10) {
        if (f31704g) {
            d(0, "Warning: getUnicodeStream");
        }
        return this.f31706a.getUnicodeStream(i10);
    }

    @Override // java.sql.ResultSet
    public SQLWarning getWarnings() {
        if (f31704g) {
            d(0, "Warning: getWarnings");
        }
        return this.f31706a.getWarnings();
    }

    @Override // java.sql.ResultSet
    public void insertRow() {
        this.f31706a.insertRow();
    }

    @Override // java.sql.ResultSet
    public boolean isAfterLast() {
        return this.f31706a.isAfterLast();
    }

    @Override // java.sql.ResultSet
    public boolean isBeforeFirst() {
        return this.f31706a.isBeforeFirst();
    }

    @Override // java.sql.ResultSet
    public boolean isClosed() {
        return true;
    }

    @Override // java.sql.ResultSet
    public boolean isFirst() {
        return this.f31706a.isFirst();
    }

    @Override // java.sql.ResultSet
    public boolean isLast() {
        return this.f31706a.isLast();
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class cls) {
        return true;
    }

    @Override // m6.o
    public String j(int i10) {
        String str = "";
        if (f31704g) {
            d(0, "getLongVarchar - index : " + i10);
            try {
                String string = this.f31706a.getString(i10);
                if (!this.f31706a.wasNull() && string != null) {
                    str = string;
                }
                d(0, "getLongVarchar - real length: " + str.length() + " V " + str);
            } catch (SQLException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            }
        } else {
            String string2 = this.f31706a.getString(i10);
            if (!this.f31706a.wasNull() && string2 != null) {
                str = string2;
            }
        }
        this.f31711f += str.length();
        return str;
    }

    @Override // m6.o
    public Date k(int i10) {
        return c(i10, false);
    }

    @Override // java.sql.ResultSet
    public boolean last() {
        return this.f31706a.last();
    }

    @Override // java.sql.ResultSet
    public void moveToCurrentRow() {
        this.f31706a.moveToCurrentRow();
    }

    @Override // java.sql.ResultSet
    public void moveToInsertRow() {
        this.f31706a.moveToInsertRow();
    }

    @Override // java.sql.ResultSet
    public boolean next() {
        this.f31711f = 0L;
        if (!f31704g) {
            return this.f31706a.next();
        }
        d(0, "next");
        try {
            return this.f31706a.next();
        } catch (SQLException e10) {
            if (this.f31708c.N()) {
                this.f31708c.Y(this.f31710e, e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.ResultSet
    public boolean previous() {
        return this.f31706a.previous();
    }

    @Override // java.sql.ResultSet
    public void refreshRow() {
        this.f31706a.refreshRow();
    }

    @Override // java.sql.ResultSet
    public boolean relative(int i10) {
        return this.f31706a.relative(i10);
    }

    @Override // java.sql.ResultSet
    public boolean rowDeleted() {
        return this.f31706a.rowDeleted();
    }

    @Override // java.sql.ResultSet
    public boolean rowInserted() {
        return this.f31706a.rowInserted();
    }

    @Override // java.sql.ResultSet
    public boolean rowUpdated() {
        return this.f31706a.rowUpdated();
    }

    @Override // java.sql.ResultSet
    public void setFetchDirection(int i10) {
        this.f31706a.setFetchDirection(i10);
    }

    @Override // java.sql.ResultSet
    public void setFetchSize(int i10) {
        this.f31706a.setFetchSize(i10);
    }

    @Override // java.sql.Wrapper
    public Object unwrap(Class cls) {
        return null;
    }

    @Override // java.sql.ResultSet
    public void updateArray(int i10, Array array) {
        this.f31706a.updateArray(i10, array);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(int i10, InputStream inputStream) {
    }

    @Override // java.sql.ResultSet
    public void updateBigDecimal(int i10, BigDecimal bigDecimal) {
        this.f31706a.updateBigDecimal(i10, bigDecimal);
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(int i10, InputStream inputStream) {
    }

    @Override // java.sql.ResultSet
    public void updateBlob(int i10, InputStream inputStream) {
    }

    @Override // java.sql.ResultSet
    public void updateBoolean(int i10, boolean z10) {
        this.f31706a.updateBoolean(i10, z10);
    }

    @Override // java.sql.ResultSet
    public void updateByte(int i10, byte b10) {
        this.f31706a.updateByte(i10, b10);
    }

    @Override // java.sql.ResultSet
    public void updateBytes(int i10, byte[] bArr) {
        this.f31706a.updateBytes(i10, bArr);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(int i10, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateClob(int i10, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateDate(int i10, java.sql.Date date) {
        this.f31706a.updateDate(i10, date);
    }

    @Override // java.sql.ResultSet
    public void updateDouble(int i10, double d10) {
        this.f31706a.updateDouble(i10, d10);
    }

    @Override // java.sql.ResultSet
    public void updateFloat(int i10, float f10) {
        this.f31706a.updateFloat(i10, f10);
    }

    @Override // java.sql.ResultSet
    public void updateInt(int i10, int i11) {
        this.f31706a.updateInt(i10, i11);
    }

    @Override // java.sql.ResultSet
    public void updateLong(int i10, long j10) {
        this.f31706a.updateLong(i10, j10);
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(int i10, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateNClob(int i10, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateNString(int i10, String str) {
    }

    @Override // java.sql.ResultSet
    public void updateNull(int i10) {
        this.f31706a.updateNull(i10);
    }

    @Override // java.sql.ResultSet
    public void updateObject(int i10, Object obj) {
        this.f31706a.updateObject(i10, obj);
    }

    @Override // java.sql.ResultSet
    public void updateRef(int i10, Ref ref) {
        this.f31706a.updateRef(i10, ref);
    }

    @Override // java.sql.ResultSet
    public void updateRow() {
        this.f31706a.updateRow();
    }

    @Override // java.sql.ResultSet
    public void updateRowId(int i10, RowId rowId) {
    }

    @Override // java.sql.ResultSet
    public void updateSQLXML(int i10, SQLXML sqlxml) {
    }

    @Override // java.sql.ResultSet
    public void updateShort(int i10, short s10) {
        this.f31706a.updateShort(i10, s10);
    }

    @Override // java.sql.ResultSet
    public void updateString(int i10, String str) {
        this.f31706a.updateString(i10, str);
    }

    @Override // java.sql.ResultSet
    public void updateTime(int i10, Time time) {
        this.f31706a.updateTime(i10, time);
    }

    @Override // java.sql.ResultSet
    public void updateTimestamp(int i10, Timestamp timestamp) {
        this.f31706a.updateTimestamp(i10, timestamp);
    }

    @Override // java.sql.ResultSet, m6.o
    public boolean wasNull() {
        if (f31704g) {
            d(0, "wasNull : " + this.f31706a.wasNull());
        }
        return this.f31706a.wasNull();
    }

    @Override // java.sql.ResultSet
    public Array getArray(String str) {
        return this.f31706a.getArray(str);
    }

    @Override // java.sql.ResultSet
    public InputStream getAsciiStream(String str) {
        if (f31704g) {
            d(0, "Warning: getAsciiStream/2");
        }
        return this.f31706a.getAsciiStream(str);
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(int i10, int i11) {
        BigDecimal bigDecimal;
        if (f31704g) {
            d(0, "getBigDecimal - index : " + i10);
            try {
                try {
                    bigDecimal = this.f31706a.getBigDecimal(i10);
                    if (bigDecimal != null) {
                        bigDecimal = bigDecimal.setScale(i11, 4);
                    }
                } catch (AbstractMethodError unused) {
                    bigDecimal = this.f31706a.getBigDecimal(i10, i11);
                }
            } catch (ArithmeticException e10) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e10);
                }
                throw e10;
            } catch (SQLException e11) {
                if (this.f31708c.N()) {
                    this.f31708c.Y(this.f31710e, e11);
                }
                throw e11;
            }
        } else {
            try {
                bigDecimal = this.f31706a.getBigDecimal(i10);
                if (bigDecimal != null) {
                    bigDecimal = bigDecimal.setScale(i11, 4);
                }
            } catch (AbstractMethodError unused2) {
                bigDecimal = this.f31706a.getBigDecimal(i10, i11);
            }
        }
        return bigDecimal == null ? new BigDecimal(0) : bigDecimal;
    }

    @Override // java.sql.ResultSet
    public InputStream getBinaryStream(String str) {
        if (f31704g) {
            d(0, "Warning: getBinaryStream/2");
        }
        return this.f31706a.getBinaryStream(str);
    }

    @Override // java.sql.ResultSet
    public Blob getBlob(String str) {
        return this.f31706a.getBlob(str);
    }

    @Override // java.sql.ResultSet
    public boolean getBoolean(String str) {
        if (f31704g) {
            d(0, "Warning: getBoolean/2");
        }
        return this.f31706a.getBoolean(str);
    }

    @Override // java.sql.ResultSet
    public byte getByte(String str) {
        if (f31704g) {
            d(0, "Warning: getByte/2");
        }
        return this.f31706a.getByte(str);
    }

    @Override // java.sql.ResultSet
    public byte[] getBytes(String str) {
        if (f31704g) {
            d(0, "Warning: getBytes/2");
        }
        return this.f31706a.getBytes(str);
    }

    @Override // java.sql.ResultSet
    public Reader getCharacterStream(String str) {
        return this.f31706a.getCharacterStream(str);
    }

    @Override // java.sql.ResultSet
    public Clob getClob(String str) {
        return this.f31706a.getClob(str);
    }

    @Override // java.sql.ResultSet
    public java.sql.Date getDate(int i10, Calendar calendar) {
        return this.f31706a.getDate(i10, calendar);
    }

    @Override // java.sql.ResultSet
    public double getDouble(String str) {
        if (f31704g) {
            d(0, "Warning: getDouble/2");
        }
        return this.f31706a.getDouble(str);
    }

    @Override // java.sql.ResultSet
    public float getFloat(String str) {
        if (f31704g) {
            d(0, "Warning: getFloat/2");
        }
        return this.f31706a.getFloat(str);
    }

    @Override // java.sql.ResultSet
    public int getInt(String str) {
        if (f31704g) {
            d(0, "Warning: getInt/2");
        }
        return this.f31706a.getInt(str);
    }

    @Override // java.sql.ResultSet
    public long getLong(String str) {
        if (f31704g) {
            d(0, "Warning: getLong/2");
        }
        return this.f31706a.getLong(str);
    }

    @Override // java.sql.ResultSet
    public Reader getNCharacterStream(String str) {
        return null;
    }

    @Override // java.sql.ResultSet
    public NClob getNClob(String str) {
        return null;
    }

    @Override // java.sql.ResultSet
    public String getNString(String str) {
        return null;
    }

    @Override // java.sql.ResultSet
    public Object getObject(int i10, Map map) {
        return this.f31706a.getObject(i10, (Map<String, Class<?>>) map);
    }

    @Override // java.sql.ResultSet
    public Ref getRef(String str) {
        return this.f31706a.getRef(str);
    }

    @Override // java.sql.ResultSet
    public RowId getRowId(String str) {
        return null;
    }

    @Override // java.sql.ResultSet
    public SQLXML getSQLXML(String str) {
        return null;
    }

    @Override // java.sql.ResultSet
    public short getShort(String str) {
        if (f31704g) {
            d(0, "Warning: getShort/2");
        }
        return this.f31706a.getShort(str);
    }

    @Override // java.sql.ResultSet
    public String getString(String str) {
        if (f31704g) {
            d(0, "Warning: getString/2");
        }
        return this.f31706a.getString(str);
    }

    @Override // java.sql.ResultSet
    public Time getTime(int i10, Calendar calendar) {
        return this.f31706a.getTime(i10, calendar);
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(int i10, Calendar calendar) {
        return this.f31706a.getTimestamp(i10, calendar);
    }

    @Override // java.sql.ResultSet
    public URL getURL(String str) {
        return this.f31706a.getURL(str);
    }

    @Override // java.sql.ResultSet
    public InputStream getUnicodeStream(String str) {
        if (f31704g) {
            d(0, "Warning: getUnicodeStream/2");
        }
        return this.f31706a.getUnicodeStream(str);
    }

    @Override // java.sql.ResultSet
    public void updateArray(String str, Array array) {
        this.f31706a.updateArray(str, array);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(int i10, InputStream inputStream, int i11) {
        this.f31706a.updateAsciiStream(i10, inputStream, i11);
    }

    @Override // java.sql.ResultSet
    public void updateBigDecimal(String str, BigDecimal bigDecimal) {
        this.f31706a.updateBigDecimal(str, bigDecimal);
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(int i10, InputStream inputStream, int i11) {
        this.f31706a.updateBinaryStream(i10, inputStream, i11);
    }

    @Override // java.sql.ResultSet
    public void updateBlob(int i10, InputStream inputStream, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateBoolean(String str, boolean z10) {
        this.f31706a.updateBoolean(str, z10);
    }

    @Override // java.sql.ResultSet
    public void updateByte(String str, byte b10) {
        this.f31706a.updateByte(str, b10);
    }

    @Override // java.sql.ResultSet
    public void updateBytes(String str, byte[] bArr) {
        this.f31706a.updateBytes(str, bArr);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(int i10, Reader reader, int i11) {
        this.f31706a.updateCharacterStream(i10, reader, i11);
    }

    @Override // java.sql.ResultSet
    public void updateClob(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateDate(String str, java.sql.Date date) {
        this.f31706a.updateDate(str, date);
    }

    @Override // java.sql.ResultSet
    public void updateDouble(String str, double d10) {
        this.f31706a.updateDouble(str, d10);
    }

    @Override // java.sql.ResultSet
    public void updateFloat(String str, float f10) {
        this.f31706a.updateFloat(str, f10);
    }

    @Override // java.sql.ResultSet
    public void updateInt(String str, int i10) {
        this.f31706a.updateInt(str, i10);
    }

    @Override // java.sql.ResultSet
    public void updateLong(String str, long j10) {
        this.f31706a.updateLong(str, j10);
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
        this.f31706a.updateNull(str);
    }

    @Override // java.sql.ResultSet
    public void updateObject(int i10, Object obj, int i11) {
        this.f31706a.updateObject(i10, obj, i11);
    }

    @Override // java.sql.ResultSet
    public void updateRef(String str, Ref ref) {
        this.f31706a.updateRef(str, ref);
    }

    @Override // java.sql.ResultSet
    public void updateRowId(String str, RowId rowId) {
    }

    @Override // java.sql.ResultSet
    public void updateSQLXML(String str, SQLXML sqlxml) {
    }

    @Override // java.sql.ResultSet
    public void updateShort(String str, short s10) {
        this.f31706a.updateShort(str, s10);
    }

    @Override // java.sql.ResultSet
    public void updateString(String str, String str2) {
        this.f31706a.updateString(str, str2);
    }

    @Override // java.sql.ResultSet
    public void updateTime(String str, Time time) {
        this.f31706a.updateTime(str, time);
    }

    @Override // java.sql.ResultSet
    public void updateTimestamp(String str, Timestamp timestamp) {
        this.f31706a.updateTimestamp(str, timestamp);
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(String str) {
        return this.f31706a.getBigDecimal(str);
    }

    @Override // java.sql.ResultSet
    public java.sql.Date getDate(String str) {
        if (f31704g) {
            d(0, "Warning: getDate/2");
        }
        return this.f31706a.getDate(str);
    }

    @Override // java.sql.ResultSet
    public Object getObject(String str) {
        if (f31704g) {
            d(0, "Warning: getObject/2");
        }
        return this.f31706a.getObject(str);
    }

    @Override // java.sql.ResultSet
    public Time getTime(String str) {
        if (f31704g) {
            d(0, "Warning: getTime/2");
        }
        return this.f31706a.getTime(str);
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(String str) {
        if (f31704g) {
            d(0, "Warning: getTimestamp");
        }
        return this.f31706a.getTimestamp(str);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(int i10, InputStream inputStream, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(int i10, InputStream inputStream, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateBlob(int i10, Blob blob) {
        this.f31706a.updateBlob(i10, blob);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateClob(int i10, Clob clob) {
        this.f31706a.updateClob(i10, clob);
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(String str, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateNClob(int i10, NClob nClob) {
    }

    @Override // java.sql.ResultSet
    public void updateObject(String str, Object obj) {
        this.f31706a.updateObject(str, obj);
    }

    @Override // java.sql.ResultSet
    public BigDecimal getBigDecimal(String str, int i10) {
        if (f31704g) {
            d(0, "Warning: getBigDecimal/2");
        }
        return this.f31706a.getBigDecimal(str, i10);
    }

    @Override // java.sql.ResultSet
    public java.sql.Date getDate(String str, Calendar calendar) {
        return this.f31706a.getDate(str, calendar);
    }

    @Override // java.sql.ResultSet
    public Object getObject(String str, Map map) {
        return this.f31706a.getObject(str, (Map<String, Class<?>>) map);
    }

    @Override // java.sql.ResultSet
    public Time getTime(String str, Calendar calendar) {
        return this.f31706a.getTime(str, calendar);
    }

    @Override // java.sql.ResultSet
    public Timestamp getTimestamp(String str, Calendar calendar) {
        return this.f31706a.getTimestamp(str, calendar);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(String str, InputStream inputStream) {
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(String str, InputStream inputStream) {
    }

    @Override // java.sql.ResultSet
    public void updateBlob(String str, InputStream inputStream) {
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(String str, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateClob(String str, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateNCharacterStream(String str, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateNClob(String str, Reader reader) {
    }

    @Override // java.sql.ResultSet
    public void updateObject(String str, Object obj, int i10) {
        this.f31706a.updateObject(str, obj, i10);
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(String str, InputStream inputStream, int i10) {
        this.f31706a.updateAsciiStream(str, inputStream, i10);
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(String str, InputStream inputStream, int i10) {
        this.f31706a.updateBinaryStream(str, inputStream, i10);
    }

    @Override // java.sql.ResultSet
    public void updateBlob(String str, InputStream inputStream, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(String str, Reader reader, int i10) {
        this.f31706a.updateCharacterStream(str, reader, i10);
    }

    @Override // java.sql.ResultSet
    public void updateClob(String str, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateNClob(String str, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateAsciiStream(String str, InputStream inputStream, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateBinaryStream(String str, InputStream inputStream, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateBlob(String str, Blob blob) {
        this.f31706a.updateBlob(str, blob);
    }

    @Override // java.sql.ResultSet
    public void updateCharacterStream(String str, Reader reader, long j10) {
    }

    @Override // java.sql.ResultSet
    public void updateClob(String str, Clob clob) {
        this.f31706a.updateClob(str, clob);
    }

    @Override // java.sql.ResultSet
    public void updateNClob(String str, NClob nClob) {
    }
}
