package n6;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.NClob;
import java.sql.Ref;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLXML;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import m6.o;

/* loaded from: classes.dex */
public final class c extends g implements CallableStatement, o {

    /* renamed from: s, reason: collision with root package name */
    private static final boolean f31655s = h2.j.f28512a;

    /* renamed from: q, reason: collision with root package name */
    private CallableStatement f31656q;

    /* renamed from: r, reason: collision with root package name */
    private d f31657r;

    public c(CallableStatement callableStatement, d dVar, int i10, String str) {
        super(callableStatement, dVar, i10, str, "");
        this.f31656q = callableStatement;
        this.f31657r = dVar;
    }

    private void w(int i10, String str) {
        if (f31655s) {
            this.f31657r.V(i10, this, str);
        }
    }

    public Date N(int i10, boolean z10) {
        if (!f31655s) {
            Timestamp timestamp = this.f31656q.getTimestamp(i10);
            return (this.f31656q.wasNull() || this.f31657r.O(timestamp)) ? h2.g.D1() : timestamp;
        }
        w(0, "getGXDateTime - index : " + i10);
        try {
            Date timestamp2 = this.f31656q.getTimestamp(i10);
            if (!this.f31656q.wasNull()) {
                if (this.f31657r.O(timestamp2)) {
                }
                w(0, "getGXDateTime - value2 : " + timestamp2);
                return timestamp2;
            }
            timestamp2 = h2.g.D1();
            w(0, "getGXDateTime - value2 : " + timestamp2);
            return timestamp2;
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // m6.o
    public UUID b(int i10) {
        if (f31655s) {
            w(0, "Warning: getGUID");
        }
        return UUID.fromString("00000000-0000-0000-0000-000000000000");
    }

    @Override // n6.g, java.sql.PreparedStatement
    public boolean execute() {
        if (!f31655s) {
            return this.f31656q.execute();
        }
        w(2, "Executing callable statement");
        try {
            boolean execute = this.f31656q.execute();
            w(2, "succesfully executed");
            return execute;
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // m6.o
    public String f(int i10, int i11) {
        if (!f31655s) {
            return this.f31656q.wasNull() ? h2.g.R1(" ", i11) : this.f31656q.getString(i10);
        }
        w(0, "getString - index : " + i10 + " length : " + i11);
        try {
            String string = this.f31656q.getString(i10);
            if (this.f31656q.wasNull()) {
                string = h2.g.R1(" ", i11);
            }
            w(0, "getString - value : " + string);
            return string;
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // m6.o
    public String g(int i10) {
        String str = "";
        if (!f31655s) {
            return this.f31656q.wasNull() ? "" : this.f31656q.getString(i10);
        }
        w(0, "getVarchar - index : " + i10);
        try {
            String string = this.f31656q.getString(i10);
            if (!this.f31656q.wasNull()) {
                str = string;
            }
            w(0, "getString - value : " + str);
            return str;
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.CallableStatement
    public Array getArray(int i10) {
        return this.f31656q.getArray(i10);
    }

    @Override // java.sql.CallableStatement
    public BigDecimal getBigDecimal(int i10) {
        return this.f31656q.getBigDecimal(i10);
    }

    @Override // java.sql.CallableStatement
    public Blob getBlob(int i10) {
        return this.f31656q.getBlob(i10);
    }

    @Override // java.sql.CallableStatement
    public boolean getBoolean(int i10) {
        if (f31655s) {
            w(0, "Warning: getBoolean");
        }
        return this.f31656q.getBoolean(i10);
    }

    @Override // java.sql.CallableStatement, m6.o
    public byte getByte(int i10) {
        byte b10;
        if (f31655s) {
            w(0, "getByte - index : " + i10);
            try {
                b10 = this.f31656q.getByte(i10);
                if (this.f31656q.wasNull()) {
                    b10 = 0;
                }
                w(0, "getByte - value : " + ((int) b10));
            } catch (SQLException e10) {
                if (this.f31657r.N()) {
                    d dVar = this.f31657r;
                    dVar.Y(dVar.C(), e10);
                }
                throw e10;
            }
        } else {
            b10 = this.f31656q.getByte(i10);
            if (this.f31656q.wasNull()) {
                return (byte) 0;
            }
        }
        return b10;
    }

    @Override // java.sql.CallableStatement
    public byte[] getBytes(int i10) {
        if (f31655s) {
            w(0, "Warning: getBytes");
        }
        return this.f31656q.getBytes(i10);
    }

    @Override // java.sql.CallableStatement
    public Reader getCharacterStream(int i10) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public Clob getClob(int i10) {
        return this.f31656q.getClob(i10);
    }

    @Override // java.sql.CallableStatement
    public java.sql.Date getDate(int i10) {
        if (f31655s) {
            w(0, "Warning: getDate");
        }
        return this.f31656q.getDate(i10);
    }

    @Override // java.sql.CallableStatement
    public double getDouble(int i10) {
        double d10 = 0.0d;
        if (!f31655s) {
            double d11 = this.f31656q.getDouble(i10);
            if (this.f31656q.wasNull()) {
                return 0.0d;
            }
            return d11;
        }
        w(0, "getDouble - index : " + i10);
        try {
            double d12 = this.f31656q.getDouble(i10);
            if (!this.f31656q.wasNull()) {
                d10 = d12;
            }
            w(0, "getDouble - value : " + d10);
            return d10;
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.CallableStatement
    public float getFloat(int i10) {
        float f10 = 0.0f;
        if (!f31655s) {
            float f11 = this.f31656q.getFloat(i10);
            if (this.f31656q.wasNull()) {
                return 0.0f;
            }
            return f11;
        }
        w(0, "getFloat - index : " + i10);
        try {
            float f12 = this.f31656q.getFloat(i10);
            if (!this.f31656q.wasNull()) {
                f10 = f12;
            }
            w(0, "getFloat - value : " + f10);
            return f10;
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.CallableStatement, m6.o
    public int getInt(int i10) {
        int i11;
        if (f31655s) {
            w(0, "getInt - index : " + i10);
            try {
                i11 = this.f31656q.getInt(i10);
                if (this.f31656q.wasNull()) {
                    i11 = 0;
                }
                w(0, "getInt - value : " + i11);
            } catch (SQLException e10) {
                if (this.f31657r.N()) {
                    d dVar = this.f31657r;
                    dVar.Y(dVar.C(), e10);
                }
                throw e10;
            }
        } else {
            i11 = this.f31656q.getInt(i10);
            if (this.f31656q.wasNull()) {
                return 0;
            }
        }
        return i11;
    }

    @Override // java.sql.CallableStatement
    public long getLong(int i10) {
        long j10 = 0;
        if (!f31655s) {
            long j11 = this.f31656q.getLong(i10);
            if (this.f31656q.wasNull()) {
                return 0L;
            }
            return j11;
        }
        w(0, "getLong - index : " + i10);
        try {
            long j12 = this.f31656q.getLong(i10);
            if (!this.f31656q.wasNull()) {
                j10 = j12;
            }
            w(0, "getLong - value : " + j10);
            return j10;
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.CallableStatement
    public Reader getNCharacterStream(int i10) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public NClob getNClob(int i10) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public String getNString(int i10) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public Object getObject(int i10) {
        if (f31655s) {
            w(0, "Warning: getObject");
        }
        return this.f31656q.getObject(i10);
    }

    @Override // java.sql.CallableStatement
    public Ref getRef(int i10) {
        return this.f31656q.getRef(i10);
    }

    @Override // java.sql.CallableStatement
    public RowId getRowId(int i10) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public SQLXML getSQLXML(int i10) {
        return null;
    }

    @Override // java.sql.CallableStatement, m6.o
    public short getShort(int i10) {
        short s10;
        if (f31655s) {
            w(0, "getShort - index : " + i10);
            try {
                s10 = this.f31656q.getShort(i10);
                if (this.f31656q.wasNull()) {
                    s10 = 0;
                }
                w(0, "getShort - value : " + ((int) s10));
            } catch (SQLException e10) {
                if (this.f31657r.N()) {
                    d dVar = this.f31657r;
                    dVar.Y(dVar.C(), e10);
                }
                throw e10;
            }
        } else {
            s10 = this.f31656q.getShort(i10);
            if (this.f31656q.wasNull()) {
                return (short) 0;
            }
        }
        return s10;
    }

    @Override // java.sql.CallableStatement
    public String getString(int i10) {
        if (f31655s) {
            w(0, "Warning: getString");
        }
        return this.f31656q.getString(i10);
    }

    @Override // java.sql.CallableStatement
    public Time getTime(int i10) {
        if (f31655s) {
            w(0, "Warning: getTime");
        }
        return this.f31656q.getTime(i10);
    }

    @Override // java.sql.CallableStatement
    public Timestamp getTimestamp(int i10) {
        if (f31655s) {
            w(0, "Warning: getTimestamp");
        }
        return this.f31656q.getTimestamp(i10);
    }

    @Override // java.sql.CallableStatement
    public URL getURL(int i10) {
        return this.f31656q.getURL(i10);
    }

    @Override // m6.o
    public String j(int i10) {
        String str = "";
        if (!f31655s) {
            String string = this.f31656q.getString(i10);
            return (this.f31656q.wasNull() || string == null) ? "" : string;
        }
        w(0, "getLongVarchar - index : " + i10);
        try {
            String string2 = this.f31656q.getString(i10);
            if (!this.f31656q.wasNull() && string2 != null) {
                str = string2;
            }
            w(0, "getLongVarchar - real length: " + str.length());
            return str;
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // m6.o
    public Date k(int i10) {
        return N(i10, false);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(int i10, int i11) {
        if (!f31655s) {
            this.f31656q.registerOutParameter(i10, i11);
            return;
        }
        w(0, "registerOutParameter - index : " + i10 + " sqlType " + i11);
        try {
            this.f31656q.registerOutParameter(i10, i11);
            w(0, "parameter Registered");
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.CallableStatement
    public void setAsciiStream(String str, InputStream inputStream) {
    }

    @Override // java.sql.CallableStatement
    public void setBigDecimal(String str, BigDecimal bigDecimal) {
        this.f31656q.setBigDecimal(str, bigDecimal);
    }

    @Override // java.sql.CallableStatement
    public void setBinaryStream(String str, InputStream inputStream) {
    }

    @Override // java.sql.CallableStatement
    public void setBlob(String str, InputStream inputStream) {
    }

    @Override // java.sql.CallableStatement
    public void setBoolean(String str, boolean z10) {
        this.f31656q.setBoolean(str, z10);
    }

    @Override // java.sql.CallableStatement
    public void setByte(String str, byte b10) {
        this.f31656q.setByte(str, b10);
    }

    @Override // java.sql.CallableStatement
    public void setBytes(String str, byte[] bArr) {
        this.f31656q.setBytes(str, bArr);
    }

    @Override // java.sql.CallableStatement
    public void setCharacterStream(String str, Reader reader) {
    }

    @Override // java.sql.CallableStatement
    public void setClob(String str, Reader reader) {
    }

    @Override // java.sql.CallableStatement
    public void setDate(String str, java.sql.Date date) {
        this.f31656q.setDate(str, date);
    }

    @Override // java.sql.CallableStatement
    public void setDouble(String str, double d10) {
        this.f31656q.setDouble(str, d10);
    }

    @Override // java.sql.CallableStatement
    public void setFloat(String str, float f10) {
        this.f31656q.setFloat(str, f10);
    }

    @Override // java.sql.CallableStatement
    public void setInt(String str, int i10) {
        this.f31656q.setInt(str, i10);
    }

    @Override // java.sql.CallableStatement
    public void setLong(String str, long j10) {
        this.f31656q.setLong(str, j10);
    }

    @Override // java.sql.CallableStatement
    public void setNCharacterStream(String str, Reader reader) {
    }

    @Override // java.sql.CallableStatement
    public void setNClob(String str, Reader reader) {
    }

    @Override // java.sql.CallableStatement
    public void setNString(String str, String str2) {
    }

    @Override // java.sql.CallableStatement
    public void setNull(String str, int i10) {
        this.f31656q.setNull(str, i10);
    }

    @Override // java.sql.CallableStatement
    public void setObject(String str, Object obj) {
        this.f31656q.setObject(str, obj);
    }

    @Override // java.sql.CallableStatement
    public void setRowId(String str, RowId rowId) {
    }

    @Override // java.sql.CallableStatement
    public void setSQLXML(String str, SQLXML sqlxml) {
    }

    @Override // java.sql.CallableStatement
    public void setShort(String str, short s10) {
        this.f31656q.setShort(str, s10);
    }

    @Override // java.sql.CallableStatement
    public void setString(String str, String str2) {
        this.f31656q.setString(str, str2);
    }

    @Override // java.sql.CallableStatement
    public void setTime(String str, Time time) {
        this.f31656q.setTime(str, time);
    }

    @Override // java.sql.CallableStatement
    public void setTimestamp(String str, Timestamp timestamp) {
        this.f31656q.setTimestamp(str, timestamp);
    }

    @Override // java.sql.CallableStatement
    public void setURL(String str, URL url) {
        this.f31656q.setURL(str, url);
    }

    @Override // java.sql.CallableStatement, m6.o
    public boolean wasNull() {
        return this.f31656q.wasNull();
    }

    @Override // java.sql.CallableStatement
    public Array getArray(String str) {
        return this.f31656q.getArray(str);
    }

    @Override // java.sql.CallableStatement
    public BigDecimal getBigDecimal(int i10, int i11) {
        if (f31655s) {
            w(0, "Warning: getBigDecimal");
        }
        return this.f31656q.getBigDecimal(i10, i11);
    }

    @Override // java.sql.CallableStatement
    public Blob getBlob(String str) {
        return this.f31656q.getBlob(str);
    }

    @Override // java.sql.CallableStatement
    public boolean getBoolean(String str) {
        return this.f31656q.getBoolean(str);
    }

    @Override // java.sql.CallableStatement
    public byte getByte(String str) {
        return this.f31656q.getByte(str);
    }

    @Override // java.sql.CallableStatement
    public byte[] getBytes(String str) {
        return this.f31656q.getBytes(str);
    }

    @Override // java.sql.CallableStatement
    public Reader getCharacterStream(String str) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public Clob getClob(String str) {
        return this.f31656q.getClob(str);
    }

    @Override // java.sql.CallableStatement
    public java.sql.Date getDate(int i10, Calendar calendar) {
        return this.f31656q.getDate(i10, calendar);
    }

    @Override // java.sql.CallableStatement
    public double getDouble(String str) {
        return this.f31656q.getDouble(str);
    }

    @Override // java.sql.CallableStatement
    public float getFloat(String str) {
        return this.f31656q.getFloat(str);
    }

    @Override // java.sql.CallableStatement
    public int getInt(String str) {
        return this.f31656q.getInt(str);
    }

    @Override // java.sql.CallableStatement
    public long getLong(String str) {
        return this.f31656q.getLong(str);
    }

    @Override // java.sql.CallableStatement
    public Reader getNCharacterStream(String str) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public NClob getNClob(String str) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public String getNString(String str) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public Object getObject(int i10, Map map) {
        return this.f31656q.getObject(i10, (Map<String, Class<?>>) map);
    }

    @Override // java.sql.CallableStatement
    public Ref getRef(String str) {
        return this.f31656q.getRef(str);
    }

    @Override // java.sql.CallableStatement
    public RowId getRowId(String str) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public SQLXML getSQLXML(String str) {
        return null;
    }

    @Override // java.sql.CallableStatement
    public short getShort(String str) {
        return this.f31656q.getShort(str);
    }

    @Override // java.sql.CallableStatement
    public String getString(String str) {
        return this.f31656q.getString(str);
    }

    @Override // java.sql.CallableStatement
    public Time getTime(int i10, Calendar calendar) {
        return this.f31656q.getTime(i10, calendar);
    }

    @Override // java.sql.CallableStatement
    public Timestamp getTimestamp(int i10, Calendar calendar) {
        return this.f31656q.getTimestamp(i10, calendar);
    }

    @Override // java.sql.CallableStatement
    public URL getURL(String str) {
        return this.f31656q.getURL(str);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(int i10, int i11, int i12) {
        if (!f31655s) {
            this.f31656q.registerOutParameter(i10, i11, i12);
            return;
        }
        w(0, "registerOutParameter - index : " + i10 + " sqlType " + i11 + " scale " + i12);
        try {
            this.f31656q.registerOutParameter(i10, i11, i12);
            w(0, "parameter Registered");
        } catch (SQLException e10) {
            if (this.f31657r.N()) {
                d dVar = this.f31657r;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.CallableStatement
    public void setAsciiStream(String str, InputStream inputStream, int i10) {
        this.f31656q.setAsciiStream(str, inputStream, i10);
    }

    @Override // java.sql.CallableStatement
    public void setBinaryStream(String str, InputStream inputStream, int i10) {
        this.f31656q.setBinaryStream(str, inputStream, i10);
    }

    @Override // java.sql.CallableStatement
    public void setBlob(String str, InputStream inputStream, long j10) {
    }

    @Override // java.sql.CallableStatement
    public void setCharacterStream(String str, Reader reader, int i10) {
        this.f31656q.setCharacterStream(str, reader, i10);
    }

    @Override // java.sql.CallableStatement
    public void setClob(String str, Reader reader, long j10) {
    }

    @Override // java.sql.CallableStatement
    public void setDate(String str, java.sql.Date date, Calendar calendar) {
        this.f31656q.setDate(str, date, calendar);
    }

    @Override // java.sql.CallableStatement
    public void setNCharacterStream(String str, Reader reader, long j10) {
    }

    @Override // java.sql.CallableStatement
    public void setNClob(String str, Reader reader, long j10) {
    }

    @Override // java.sql.CallableStatement
    public void setNull(String str, int i10, String str2) {
        this.f31656q.setNull(str, i10, str2);
    }

    @Override // java.sql.CallableStatement
    public void setObject(String str, Object obj, int i10) {
        this.f31656q.setObject(str, obj, i10);
    }

    @Override // java.sql.CallableStatement
    public void setTime(String str, Time time, Calendar calendar) {
        this.f31656q.setTime(str, time, calendar);
    }

    @Override // java.sql.CallableStatement
    public void setTimestamp(String str, Timestamp timestamp, Calendar calendar) {
        this.f31656q.setTimestamp(str, timestamp, calendar);
    }

    @Override // java.sql.CallableStatement
    public BigDecimal getBigDecimal(String str) {
        return this.f31656q.getBigDecimal(str);
    }

    @Override // java.sql.CallableStatement
    public java.sql.Date getDate(String str) {
        return this.f31656q.getDate(str);
    }

    @Override // java.sql.CallableStatement
    public Object getObject(String str) {
        return this.f31656q.getObject(str);
    }

    @Override // java.sql.CallableStatement
    public Time getTime(String str) {
        return this.f31656q.getTime(str);
    }

    @Override // java.sql.CallableStatement
    public Timestamp getTimestamp(String str) {
        return this.f31656q.getTimestamp(str);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(int i10, int i11, String str) {
        this.f31656q.registerOutParameter(i10, i11, str);
    }

    @Override // java.sql.CallableStatement
    public void setAsciiStream(String str, InputStream inputStream, long j10) {
    }

    @Override // java.sql.CallableStatement
    public void setBinaryStream(String str, InputStream inputStream, long j10) {
    }

    @Override // java.sql.CallableStatement
    public void setBlob(String str, Blob blob) {
    }

    @Override // java.sql.CallableStatement
    public void setCharacterStream(String str, Reader reader, long j10) {
    }

    @Override // java.sql.CallableStatement
    public void setClob(String str, Clob clob) {
    }

    @Override // java.sql.CallableStatement
    public void setNClob(String str, NClob nClob) {
    }

    @Override // java.sql.CallableStatement
    public void setObject(String str, Object obj, int i10, int i11) {
        this.f31656q.setObject(str, obj, i10, i11);
    }

    @Override // java.sql.CallableStatement
    public java.sql.Date getDate(String str, Calendar calendar) {
        return this.f31656q.getDate(str, calendar);
    }

    @Override // java.sql.CallableStatement
    public Object getObject(String str, Map map) {
        return this.f31656q.getObject(str, (Map<String, Class<?>>) map);
    }

    @Override // java.sql.CallableStatement
    public Time getTime(String str, Calendar calendar) {
        return this.f31656q.getTime(str, calendar);
    }

    @Override // java.sql.CallableStatement
    public Timestamp getTimestamp(String str, Calendar calendar) {
        return this.f31656q.getTimestamp(str, calendar);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(String str, int i10) {
        this.f31656q.registerOutParameter(str, i10);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(String str, int i10, int i11) {
        this.f31656q.registerOutParameter(str, i10, i11);
    }

    @Override // java.sql.CallableStatement
    public void registerOutParameter(String str, int i10, String str2) {
        this.f31656q.registerOutParameter(str, i10, str2);
    }
}
