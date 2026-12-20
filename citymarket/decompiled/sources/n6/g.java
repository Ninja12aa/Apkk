package n6;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringBufferInputStream;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Array;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.NClob;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.Ref;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.RowId;
import java.sql.SQLException;
import java.sql.SQLXML;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.UUID;
import java.util.Vector;
import m6.p;

/* loaded from: classes.dex */
public class g extends i implements PreparedStatement, p, k6.h {

    /* renamed from: m, reason: collision with root package name */
    private static final boolean f31692m = h2.j.f28512a;

    /* renamed from: n, reason: collision with root package name */
    public static boolean f31693n = false;

    /* renamed from: o, reason: collision with root package name */
    public static boolean f31694o = true;

    /* renamed from: p, reason: collision with root package name */
    public static boolean f31695p = false;

    /* renamed from: e, reason: collision with root package name */
    private PreparedStatement f31696e;

    /* renamed from: f, reason: collision with root package name */
    private String f31697f;

    /* renamed from: g, reason: collision with root package name */
    private String f31698g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f31699h;

    /* renamed from: i, reason: collision with root package name */
    private long f31700i;

    /* renamed from: j, reason: collision with root package name */
    private Vector f31701j;

    /* renamed from: k, reason: collision with root package name */
    boolean f31702k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f31703l;

    public g(PreparedStatement preparedStatement, d dVar, int i10, String str, String str2) {
        this(preparedStatement, dVar, i10, str, str2, false);
    }

    private boolean C(Date date) {
        return date.equals(h2.g.D1()) || date.before(this.f31714b.G());
    }

    private void J(int i10, String str, boolean z10) {
        String d22 = h2.g.d2(str);
        int length = d22.length();
        if (!f31692m) {
            if ((length <= 0 || !this.f31714b.r().v()) && !(length == 0 && this.f31714b.r().w())) {
                M(i10, d22, length);
                return;
            } else {
                this.f31696e.setAsciiStream(i10, (InputStream) new StringBufferInputStream(d22), length);
                return;
            }
        }
        w(0, "setLongVarcharString - index : " + i10 + " length " + length);
        if (length > 0) {
            try {
                if (!this.f31714b.r().v()) {
                }
                this.f31696e.setAsciiStream(i10, (InputStream) new StringBufferInputStream(d22), length);
            } catch (SQLException e10) {
                if (this.f31714b.N()) {
                    d dVar = this.f31714b;
                    dVar.Y(dVar.C(), e10);
                }
                throw e10;
            }
        }
        if (length != 0 || !this.f31714b.r().w()) {
            M(i10, d22, length);
            return;
        }
        this.f31696e.setAsciiStream(i10, (InputStream) new StringBufferInputStream(d22), length);
    }

    private void u() {
        Enumeration elements = this.f31701j.elements();
        while (elements.hasMoreElements()) {
            try {
                ((InputStream) elements.nextElement()).close();
            } catch (IOException e10) {
                if (f31692m) {
                    System.err.println("Error closing stream: " + e10.getMessage());
                }
            }
        }
        this.f31701j.removeAllElements();
    }

    private void w(int i10, String str) {
        if (f31692m) {
            this.f31714b.V(i10, this, str);
        }
    }

    public void F(int i10, Date date, boolean z10, boolean z11, boolean z12) {
        Timestamp timestamp;
        if (z10 && !date.equals(h2.g.D1())) {
            Date G = this.f31714b.G();
            G.setHours(date.getHours());
            G.setMinutes(date.getMinutes());
            G.setSeconds(date.getSeconds());
            date = z12 ? h2.g.f0(G, h2.g.q1(date) / 1000.0d) : G;
        }
        if (!z11) {
            date = this.f31714b.p().u(date, z12);
        }
        if (!f31692m) {
            PreparedStatement preparedStatement = this.f31696e;
            if (z12) {
                if (C(date)) {
                    date = this.f31714b.G();
                }
                timestamp = new Timestamp(date.getTime());
            } else {
                timestamp = new Timestamp((C(date) ? this.f31714b.G() : h2.g.U1(date)).getTime());
            }
            preparedStatement.setTimestamp(i10, timestamp);
            return;
        }
        w(0, "setDateTime - index : " + i10 + " value : " + date + " isnull " + date.equals(h2.g.D1()));
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("setDateTime - index : ");
            sb2.append(i10);
            sb2.append(" time : ");
            sb2.append(new Timestamp(date.equals(h2.g.D1()) ? this.f31714b.G().getTime() : date.getTime()));
            w(0, sb2.toString());
            PreparedStatement preparedStatement2 = this.f31696e;
            if (C(date)) {
                date = this.f31714b.G();
            }
            preparedStatement2.setTimestamp(i10, new Timestamp(date.getTime()));
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    public void G(int i10) {
        this.f31715c = i10;
    }

    public void M(int i10, String str, int i11) {
        if (!f31692m) {
            this.f31696e.setString(i10, h2.g.F1(str, i11, " "));
            return;
        }
        w(0, "setString - index : " + i10 + " value : " + str + " length " + i11);
        try {
            this.f31696e.setString(i10, h2.g.F1(str, i11, " "));
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // m6.p
    public void a(int i10, String str, int i11) {
        String e12 = h2.g.e1(h2.g.d2(str), i11);
        if (!f31692m) {
            this.f31696e.setString(i10, e12);
            return;
        }
        w(0, "setVarchar - index : " + i10 + " length " + e12.length());
        try {
            this.f31696e.setString(i10, e12);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void addBatch() {
        this.f31696e.addBatch();
    }

    @Override // m6.p
    public void c(int i10, String str, int i11) {
        w(0, "setString - index : " + i10 + " original value : " + str);
        String F1 = h2.g.F1(str, i11, " ");
        if (!f31692m) {
            this.f31696e.setString(i10, F1);
            return;
        }
        w(0, "setString - index : " + i10 + " value : " + F1);
        try {
            this.f31696e.setString(i10, F1);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement, k6.h
    public void clearParameters() {
        if (!f31692m) {
            this.f31696e.clearParameters();
            return;
        }
        w(0, "Warning: clearParameters");
        try {
            this.f31696e.clearParameters();
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // n6.i, java.sql.Statement, java.lang.AutoCloseable
    public void close() {
        super.close();
    }

    @Override // m6.p
    public void d(int i10, String str, boolean z10) {
        this.f31702k = z10;
        h(i10, str);
        this.f31702k = false;
    }

    @Override // m6.p
    public void e(int i10, Date date, boolean z10) {
        F(i10, date, z10, false, false);
    }

    public boolean execute() {
        try {
            if (!f31692m) {
                try {
                    return this.f31696e.execute();
                } catch (SQLException e10) {
                    throw e10;
                }
            }
            w(0, "Warning: execute");
            try {
                try {
                    return this.f31696e.execute();
                } finally {
                }
            } catch (SQLException e11) {
                if (this.f31714b.N()) {
                    d dVar = this.f31714b;
                    dVar.Y(dVar.C(), e11);
                }
                throw e11;
            }
        } finally {
        }
    }

    @Override // n6.i, java.sql.Statement
    public int[] executeBatch() {
        int[] iArr;
        SQLException sQLException = null;
        try {
            if (f31692m) {
                w(2, "executeBatch");
            }
            iArr = super.executeBatch();
        } catch (SQLException e10) {
            if (f31692m && this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            iArr = null;
            sQLException = e10;
        }
        u();
        this.f31714b.u0(this);
        if (sQLException == null) {
            return iArr;
        }
        throw sQLException;
    }

    @Override // java.sql.PreparedStatement
    public ResultSet executeQuery() {
        return n(false);
    }

    @Override // java.sql.PreparedStatement, k6.h
    public int executeUpdate() {
        SQLException sQLException;
        int i10;
        PreparedStatement preparedStatement;
        try {
            if (f31692m) {
                w(2, "executeUpdate");
                preparedStatement = this.f31696e;
            } else {
                preparedStatement = this.f31696e;
            }
            i10 = preparedStatement.executeUpdate();
            sQLException = null;
        } catch (SQLException e10) {
            if (f31692m && this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            sQLException = e10;
            i10 = 0;
        }
        u();
        this.f31714b.u0(this);
        if (sQLException == null) {
            return i10;
        }
        throw sQLException;
    }

    @Override // java.sql.PreparedStatement
    public ResultSetMetaData getMetaData() {
        return this.f31696e.getMetaData();
    }

    @Override // java.sql.PreparedStatement
    public ParameterMetaData getParameterMetaData() {
        return this.f31696e.getParameterMetaData();
    }

    @Override // m6.p
    public void h(int i10, String str) {
        J(i10, str, false);
    }

    @Override // m6.p
    public void i(int i10, String str, int i11, boolean z10) {
        this.f31702k = z10;
        a(i10, str, i11);
        this.f31702k = false;
    }

    @Override // k6.h
    public synchronized ResultSet n(boolean z10) {
        try {
            if (this.f31714b.r().j() && this.f31696e.getQueryTimeout() > 0) {
                setQueryTimeout(0);
            }
        } catch (SQLException unused) {
        }
        if (!f31692m) {
            try {
                try {
                    h hVar = new h(this.f31714b.r().h(this.f31696e, z10), this, this.f31714b, this.f31715c);
                    u();
                    this.f31700i = System.currentTimeMillis();
                    return hVar;
                } catch (SQLException e10) {
                    throw e10;
                }
            } finally {
            }
        }
        try {
            if (this.f31714b.r().j()) {
                w(0, "executeQuery start timeout " + this.f31696e.getQueryTimeout());
            }
        } catch (SQLException unused2) {
        }
        try {
            try {
                h hVar2 = new h(this.f31714b.r().h(this.f31696e, z10), this, this.f31714b, this.f31715c);
                w(2, "executeQuery - id = " + this + " - " + e.e(hVar2));
                return hVar2;
            } finally {
            }
        } catch (SQLException e11) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e11);
            }
            throw e11;
        }
    }

    @Override // m6.p
    public void p(int i10, UUID uuid) {
        if (!f31692m) {
            this.f31696e.setString(i10, uuid.toString());
            return;
        }
        w(0, "setGUID - index : " + i10 + " value : " + uuid.toString());
        try {
            this.f31696e.setString(i10, uuid.toString());
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setArray(int i10, Array array) {
        this.f31696e.setArray(i10, array);
    }

    @Override // java.sql.PreparedStatement
    public void setAsciiStream(int i10, InputStream inputStream) {
    }

    @Override // java.sql.PreparedStatement
    public void setBigDecimal(int i10, BigDecimal bigDecimal) {
        if (!f31692m) {
            this.f31696e.setBigDecimal(i10, bigDecimal);
            return;
        }
        w(0, "Warning: setBigDecimal - index : " + i10 + " value : " + bigDecimal);
        try {
            this.f31696e.setBigDecimal(i10, bigDecimal);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setBinaryStream(int i10, InputStream inputStream) {
    }

    @Override // java.sql.PreparedStatement
    public void setBlob(int i10, InputStream inputStream) {
    }

    @Override // java.sql.PreparedStatement
    public void setBoolean(int i10, boolean z10) {
        if (!f31692m) {
            this.f31696e.setBoolean(i10, z10);
            return;
        }
        w(0, "setBoolean - index : " + i10 + " value : " + z10);
        try {
            this.f31696e.setBoolean(i10, z10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement, m6.p
    public void setByte(int i10, byte b10) {
        if (!f31692m) {
            this.f31696e.setByte(i10, b10);
            return;
        }
        w(0, "setByte - index : " + i10 + " value : " + ((int) b10));
        try {
            this.f31696e.setByte(i10, b10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setBytes(int i10, byte[] bArr) {
        if (!f31692m) {
            this.f31696e.setBytes(i10, bArr);
            return;
        }
        w(0, "setBytes - index : " + i10 + " value : " + Arrays.toString(bArr));
        try {
            this.f31696e.setBytes(i10, bArr);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setCharacterStream(int i10, Reader reader) {
    }

    @Override // java.sql.PreparedStatement
    public void setClob(int i10, Reader reader) {
    }

    @Override // java.sql.PreparedStatement
    public void setDate(int i10, java.sql.Date date) {
        if (!f31692m) {
            if (this.f31714b.r().u()) {
                F(i10, date, false, true, false);
                return;
            } else {
                this.f31696e.setDate(i10, date);
                return;
            }
        }
        w(0, "setDateSQL - index : " + i10 + " value : " + date);
        try {
            if (this.f31714b.r().u()) {
                F(i10, date, false, true, false);
            } else {
                this.f31696e.setDate(i10, date);
            }
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setDouble(int i10, double d10) {
        if (!f31692m) {
            this.f31696e.setDouble(i10, d10);
            return;
        }
        w(0, "setDouble - index : " + i10 + " value : " + d10);
        try {
            this.f31696e.setDouble(i10, d10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setFloat(int i10, float f10) {
        if (!f31692m) {
            this.f31696e.setFloat(i10, f10);
            return;
        }
        w(0, "setFloat - index : " + i10 + " value : " + f10);
        try {
            this.f31696e.setFloat(i10, f10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement, m6.p
    public void setInt(int i10, int i11) {
        if (!f31692m) {
            this.f31696e.setInt(i10, i11);
            return;
        }
        w(0, "setInt - index : " + i10 + " value : " + i11);
        try {
            this.f31696e.setInt(i10, i11);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement, m6.p
    public void setLong(int i10, long j10) {
        if (!f31692m) {
            this.f31696e.setLong(i10, j10);
            return;
        }
        w(0, "setLong - index : " + i10 + " value : " + j10);
        try {
            this.f31696e.setLong(i10, j10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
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

    @Override // java.sql.PreparedStatement, m6.p
    public void setNull(int i10, int i11) {
        if (!f31692m) {
            this.f31696e.setNull(i10, i11);
            return;
        }
        w(0, "setNull - index : " + i10 + " sqlType : " + i11);
        try {
            this.f31696e.setNull(i10, i11);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setObject(int i10, Object obj) {
        if (!f31692m) {
            this.f31696e.setObject(i10, obj);
            return;
        }
        w(0, "Warning: setObject - index : " + i10 + " value : " + obj);
        try {
            this.f31696e.setObject(i10, obj);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setRef(int i10, Ref ref) {
        this.f31696e.setRef(i10, ref);
    }

    @Override // java.sql.PreparedStatement
    public void setRowId(int i10, RowId rowId) {
    }

    @Override // java.sql.PreparedStatement
    public void setSQLXML(int i10, SQLXML sqlxml) {
    }

    @Override // java.sql.PreparedStatement, m6.p
    public void setShort(int i10, short s10) {
        if (!f31692m) {
            this.f31696e.setShort(i10, s10);
            return;
        }
        w(0, "setShort - index : " + i10 + " value : " + ((int) s10));
        try {
            this.f31696e.setShort(i10, s10);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setString(int i10, String str) {
        if (f31692m) {
            w(0, "Warning: setString: " + str);
        }
        this.f31696e.setString(i10, str);
    }

    @Override // java.sql.PreparedStatement
    public void setTime(int i10, Time time) {
        if (!f31692m) {
            this.f31696e.setTime(i10, time);
            return;
        }
        w(0, "Warning: setTime - index : " + i10 + " value : " + time);
        try {
            this.f31696e.setTime(i10, time);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setTimestamp(int i10, Timestamp timestamp) {
        if (!f31692m) {
            this.f31696e.setTimestamp(i10, timestamp);
            return;
        }
        w(0, "Warning: setTimestamp - index : " + i10 + " value : " + timestamp);
        try {
            this.f31696e.setTimestamp(i10, timestamp);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setURL(int i10, URL url) {
        this.f31696e.setURL(i10, url);
    }

    @Override // java.sql.PreparedStatement
    public void setUnicodeStream(int i10, InputStream inputStream, int i11) {
        if (!f31692m) {
            this.f31696e.setUnicodeStream(i10, inputStream, i11);
            return;
        }
        w(0, "Warning: setUnicodeStream - index : " + i10 + " length : " + i11);
        try {
            this.f31696e.setUnicodeStream(i10, inputStream, i11);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    public String v() {
        return this.f31697f;
    }

    public g(PreparedStatement preparedStatement, d dVar, int i10, String str, String str2, boolean z10) {
        super(preparedStatement, dVar, i10);
        this.f31702k = true;
        this.f31703l = false;
        this.f31696e = preparedStatement;
        this.f31714b = dVar;
        this.f31697f = str;
        this.f31698g = str2;
        this.f31699h = z10;
        this.f31700i = System.currentTimeMillis();
        this.f31701j = new Vector();
    }

    @Override // java.sql.PreparedStatement
    public void setAsciiStream(int i10, InputStream inputStream, int i11) {
        if (!f31692m) {
            this.f31696e.setAsciiStream(i10, inputStream, i11);
            return;
        }
        w(0, "setAsciiStream - index : " + i10 + " length : " + i11);
        try {
            this.f31696e.setAsciiStream(i10, inputStream, i11);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setBinaryStream(int i10, InputStream inputStream, int i11) {
        if (!f31692m) {
            this.f31696e.setBinaryStream(i10, inputStream, i11);
            this.f31701j.addElement(inputStream);
            return;
        }
        w(0, "Warning: setBinaryStream - index : " + i10 + " length : " + i11);
        try {
            this.f31696e.setBinaryStream(i10, inputStream, i11);
            this.f31701j.addElement(inputStream);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setBlob(int i10, InputStream inputStream, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setCharacterStream(int i10, Reader reader, int i11) {
        this.f31696e.setCharacterStream(i10, reader, i11);
    }

    @Override // java.sql.PreparedStatement
    public void setClob(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setDate(int i10, java.sql.Date date, Calendar calendar) {
        this.f31696e.setDate(i10, date, calendar);
    }

    @Override // java.sql.PreparedStatement
    public void setNCharacterStream(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setNClob(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setNull(int i10, int i11, String str) {
        this.f31696e.setNull(i10, i11, str);
    }

    @Override // java.sql.PreparedStatement
    public void setObject(int i10, Object obj, int i11) {
        if (!f31692m) {
            this.f31696e.setObject(i10, obj, i11);
            return;
        }
        w(0, "Warning: setObject - index : " + i10 + " value : " + obj + " targetSqlType : " + i11);
        try {
            this.f31696e.setObject(i10, obj, i11);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }

    @Override // java.sql.PreparedStatement
    public void setTime(int i10, Time time, Calendar calendar) {
        this.f31696e.setTime(i10, time, calendar);
    }

    @Override // java.sql.PreparedStatement
    public void setTimestamp(int i10, Timestamp timestamp, Calendar calendar) {
        this.f31696e.setTimestamp(i10, timestamp, calendar);
    }

    @Override // java.sql.PreparedStatement
    public void setAsciiStream(int i10, InputStream inputStream, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setBinaryStream(int i10, InputStream inputStream, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setBlob(int i10, Blob blob) {
        this.f31696e.setBlob(i10, blob);
    }

    @Override // java.sql.PreparedStatement
    public void setCharacterStream(int i10, Reader reader, long j10) {
    }

    @Override // java.sql.PreparedStatement
    public void setClob(int i10, Clob clob) {
        this.f31696e.setClob(i10, clob);
    }

    @Override // java.sql.PreparedStatement
    public void setNClob(int i10, NClob nClob) {
    }

    @Override // java.sql.PreparedStatement
    public void setObject(int i10, Object obj, int i11, int i12) {
        if (!f31692m) {
            this.f31696e.setObject(i10, obj, i11, i12);
            return;
        }
        w(0, "Warning: setObject - index : " + i10 + " value : " + obj + " targetSqlType : " + i11 + " scale: " + i12);
        try {
            this.f31696e.setObject(i10, obj, i11, i12);
        } catch (SQLException e10) {
            if (this.f31714b.N()) {
                d dVar = this.f31714b;
                dVar.Y(dVar.C(), e10);
            }
            throw e10;
        }
    }
}
