package org.sqldroid;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.lang.reflect.Method;
import java.sql.SQLException;

/* loaded from: classes3.dex */
public class SQLiteDatabase {
    protected String dbQname;
    protected Method getChangedRowCount;
    protected android.database.sqlite.SQLiteDatabase sqliteDatabase;
    protected long timeout;

    /* renamed from: org.sqldroid.SQLiteDatabase$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$sqldroid$SQLiteDatabase$Transaction;

        static {
            int[] iArr = new int[Transaction.values().length];
            $SwitchMap$org$sqldroid$SQLiteDatabase$Transaction = iArr;
            try {
                iArr[Transaction.setTransactionSuccessful.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$sqldroid$SQLiteDatabase$Transaction[Transaction.beginTransaction.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$sqldroid$SQLiteDatabase$Transaction[Transaction.endTransaction.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$sqldroid$SQLiteDatabase$Transaction[Transaction.close.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    protected enum Transaction {
        setTransactionSuccessful,
        endTransaction,
        close,
        beginTransaction
    }

    public SQLiteDatabase(String str, long j10) {
        this.dbQname = str;
        this.timeout = j10;
        long currentTimeMillis = System.currentTimeMillis();
        long j11 = 0;
        do {
            try {
                this.sqliteDatabase = android.database.sqlite.SQLiteDatabase.openDatabase(str, null, 268435456);
            } catch (SQLiteException e10) {
                if (!isLockedException(e10)) {
                    throw SQLDroidConnection.chainException(e10);
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException unused) {
                }
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                if (currentTimeMillis2 >= j10) {
                    throw SQLDroidConnection.chainException(e10);
                }
                j11 = currentTimeMillis2;
            }
            if (this.sqliteDatabase != null) {
                return;
            }
        } while (j11 < j10);
    }

    public void beginTransaction() {
        execNoArgVoidMethod(Transaction.beginTransaction);
    }

    public int changedRowCount() {
        if (this.getChangedRowCount == null) {
            try {
                try {
                    this.getChangedRowCount = this.sqliteDatabase.getClass().getMethod("changedRowCount", null);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                Method declaredMethod = this.sqliteDatabase.getClass().getDeclaredMethod("lastChangeCount", null);
                this.getChangedRowCount = declaredMethod;
                declaredMethod.setAccessible(true);
            }
        }
        Method method = this.getChangedRowCount;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.sqliteDatabase, null)).intValue();
            } catch (Exception unused3) {
            }
        }
        return 1;
    }

    public void close() {
        execNoArgVoidMethod(Transaction.close);
    }

    public void endTransaction() {
        execNoArgVoidMethod(Transaction.endTransaction);
    }

    public void execNoArgVoidMethod(Transaction transaction) {
        int i10;
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = 0;
        do {
            try {
                i10 = AnonymousClass1.$SwitchMap$org$sqldroid$SQLiteDatabase$Transaction[transaction.ordinal()];
            } catch (SQLiteException e10) {
                if (!isLockedException(e10)) {
                    throw SQLDroidConnection.chainException(e10);
                }
                j10 = System.currentTimeMillis() - currentTimeMillis;
            }
            if (i10 == 1) {
                this.sqliteDatabase.setTransactionSuccessful();
                return;
            }
            if (i10 == 2) {
                this.sqliteDatabase.beginTransaction();
                return;
            } else if (i10 == 3) {
                this.sqliteDatabase.endTransaction();
                return;
            } else if (i10 == 4) {
                this.sqliteDatabase.close();
                return;
            }
        } while (j10 < this.timeout);
        throw new SQLException("Timeout Expired");
    }

    public void execSQL(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        do {
            try {
                this.sqliteDatabase.execSQL(str);
                return;
            } catch (SQLiteException e10) {
                if (!isLockedException(e10)) {
                    throw SQLDroidConnection.chainException(e10);
                }
            }
        } while (System.currentTimeMillis() - currentTimeMillis < this.timeout);
        throw new SQLException("Timeout Expired");
    }

    public android.database.sqlite.SQLiteDatabase getSqliteDatabase() {
        return this.sqliteDatabase;
    }

    protected boolean isLockedException(SQLiteException sQLiteException) {
        return Class.forName("android.database.sqlite.SQLiteDatabaseLockedException", false, getClass().getClassLoader()).isAssignableFrom(sQLiteException.getClass());
    }

    public Cursor rawQuery(String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        do {
            try {
                return this.sqliteDatabase.rawQuery(str, strArr);
            } catch (SQLiteException e10) {
                if (!isLockedException(e10)) {
                    throw SQLDroidConnection.chainException(e10);
                }
            }
        } while (System.currentTimeMillis() - currentTimeMillis < this.timeout);
        throw new SQLException("Timeout Expired");
    }

    public void setTransactionSuccessful() {
        execNoArgVoidMethod(Transaction.setTransactionSuccessful);
    }

    public void execSQL(String str, Object[] objArr) {
        long currentTimeMillis = System.currentTimeMillis();
        do {
            try {
                this.sqliteDatabase.execSQL(str, objArr);
                return;
            } catch (SQLiteException e10) {
                if (!isLockedException(e10)) {
                    throw SQLDroidConnection.chainException(e10);
                }
            }
        } while (System.currentTimeMillis() - currentTimeMillis < this.timeout);
        throw new SQLException("Timeout Expired");
    }
}
