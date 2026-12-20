package com.google.android.gms.internal.measurement;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H6 {
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    public static void a(S5.N2 n10, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws Throwable {
        SQLiteException e10;
        Cursor cursorQuery;
        S5.L2 l9 = n10.f6998i;
        Cursor cursor = null;
        try {
            cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{Constants.NAME}, "name=?", new String[]{str}, null, null, null);
            try {
                try {
                    boolean zMoveToFirst = cursorQuery.moveToFirst();
                    cursorQuery.close();
                    if (!zMoveToFirst) {
                        sQLiteDatabase.execSQL(str2);
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    l9.c(str, e10, "Error querying for table");
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        try {
            HashSet hashSet = new HashSet();
            StringBuilder sb2 = new StringBuilder(str.length() + 22);
            sb2.append("SELECT * FROM ");
            sb2.append(str);
            sb2.append(" LIMIT 0");
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sb2.toString(), null);
            try {
                Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                cursorRawQuery.close();
                for (String str4 : str3.split(",")) {
                    if (!hashSet.remove(str4)) {
                        StringBuilder sb3 = new StringBuilder(str.length() + 35 + String.valueOf(str4).length());
                        sb3.append("Table ");
                        sb3.append(str);
                        sb3.append(" is missing required column: ");
                        sb3.append(str4);
                        throw new SQLiteException(sb3.toString());
                    }
                }
                if (strArr != null) {
                    for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                        if (!hashSet.remove(strArr[i10])) {
                            sQLiteDatabase.execSQL(strArr[i10 + 1]);
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    return;
                }
                l9.c(str, TextUtils.join(", ", hashSet), "Table has extra columns. table, columns");
            } catch (Throwable th3) {
                cursorRawQuery.close();
                throw th3;
            }
        } catch (SQLiteException e13) {
            n10.f6995f.b(str, "Failed to verify columns on table that was just created");
            throw e13;
        }
    }

    public static void b(S5.N2 n10, SQLiteDatabase sQLiteDatabase) {
        int i10 = Y4.f17834a;
        String path = sQLiteDatabase.getPath();
        int i11 = AbstractC1606d5.f17958a;
        File file = new File(path);
        boolean readable = file.setReadable(false, false);
        S5.L2 l9 = n10.f6998i;
        if (!readable) {
            l9.a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            l9.a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            l9.a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        l9.a("Failed to turn on database write permission for owner");
    }
}
