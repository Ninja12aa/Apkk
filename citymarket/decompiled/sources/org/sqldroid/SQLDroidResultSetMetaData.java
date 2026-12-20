package org.sqldroid;

import android.database.Cursor;
import java.lang.reflect.Method;
import java.sql.ResultSetMetaData;

/* loaded from: classes3.dex */
public class SQLDroidResultSetMetaData implements ResultSetMetaData {
    private final Cursor cursor;
    private Method getType;

    public SQLDroidResultSetMetaData(Cursor cursor) {
        if (cursor == null) {
            throw new NullPointerException("Cursor required to be not null.");
        }
        this.cursor = cursor;
        try {
            this.getType = Cursor.class.getMethod("getType", Integer.class);
        } catch (Exception unused) {
            this.getType = null;
        }
    }

    private int getType(Cursor cursor, int i10) {
        try {
            return ((Integer) this.getType.invoke(cursor, Integer.valueOf(i10))).intValue();
        } catch (Exception unused) {
            return 1111;
        }
    }

    @Override // java.sql.ResultSetMetaData
    public String getCatalogName(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSetMetaData
    public String getColumnClassName(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSetMetaData
    public int getColumnCount() {
        return this.cursor.getColumnCount();
    }

    @Override // java.sql.ResultSetMetaData
    public int getColumnDisplaySize(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.ResultSetMetaData
    public String getColumnLabel(int i10) {
        return this.cursor.getColumnName(i10 - 1);
    }

    @Override // java.sql.ResultSetMetaData
    public String getColumnName(int i10) {
        return this.cursor.getColumnName(i10 - 1);
    }

    @Override // java.sql.ResultSetMetaData
    public int getColumnType(int i10) {
        boolean z10;
        int position = this.cursor.getPosition();
        int i11 = 0;
        if (this.cursor.isBeforeFirst() || this.cursor.isAfterLast()) {
            if (this.cursor.getCount() != 0 && !this.cursor.isAfterLast()) {
                this.cursor.moveToFirst();
                z10 = true;
            }
            return i11;
        }
        z10 = false;
        int type = getType(this.cursor, i10 - 1);
        if (type != 0) {
            if (type == 1) {
                i11 = 4;
            } else if (type == 2) {
                i11 = 6;
            } else if (type == 3) {
                i11 = 12;
            } else if (type == 4) {
                i11 = 2004;
            }
        }
        if (z10) {
            this.cursor.moveToPosition(position);
        }
        return i11;
    }

    @Override // java.sql.ResultSetMetaData
    public String getColumnTypeName(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSetMetaData
    public int getPrecision(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.ResultSetMetaData
    public int getScale(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.ResultSetMetaData
    public String getSchemaName(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSetMetaData
    public String getTableName(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }

    @Override // java.sql.ResultSetMetaData
    public boolean isAutoIncrement(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSetMetaData
    public boolean isCaseSensitive(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSetMetaData
    public boolean isCurrency(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSetMetaData
    public boolean isDefinitelyWritable(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSetMetaData
    public int isNullable(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return 0;
    }

    @Override // java.sql.ResultSetMetaData
    public boolean isReadOnly(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSetMetaData
    public boolean isSearchable(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSetMetaData
    public boolean isSigned(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.Wrapper
    public boolean isWrapperFor(Class<?> cls) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.ResultSetMetaData
    public boolean isWritable(int i10) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return false;
    }

    @Override // java.sql.Wrapper
    public <T> T unwrap(Class<T> cls) {
        System.err.println(" ********************* not implemented @ " + DebugPrinter.getFileName() + " line " + DebugPrinter.getLineNumber());
        return null;
    }
}
