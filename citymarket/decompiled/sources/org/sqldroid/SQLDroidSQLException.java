package org.sqldroid;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.sql.SQLException;

/* loaded from: classes3.dex */
public class SQLDroidSQLException extends SQLException {
    android.database.SQLException sqlException;

    public SQLDroidSQLException(android.database.SQLException sQLException) {
        this.sqlException = sQLException;
    }

    public boolean equals(Object obj) {
        return this.sqlException.equals(obj);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this.sqlException.fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.sqlException.getCause();
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.sqlException.getLocalizedMessage();
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.sqlException.getMessage();
    }

    @Override // java.lang.Throwable
    public StackTraceElement[] getStackTrace() {
        return this.sqlException.getStackTrace();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        this.sqlException.printStackTrace();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.sqlException.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        this.sqlException.printStackTrace(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        android.database.SQLException sQLException = this.sqlException;
        if (sQLException != null) {
            sQLException.printStackTrace(printWriter);
        }
    }
}
