package t5;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import i4.c0;
import i4.d0;
import u3.g0;
import x3.c;

/* loaded from: classes.dex */
public class a extends SQLiteOpenHelper {
    public a(Context context) {
        super(context, "proximityAlertsManager", (SQLiteDatabase.CursorFactory) null, 1);
    }

    public long a(c0 c0Var) {
        String p10 = c.p(c0Var.h().e());
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, c0Var.i());
        contentValues.put("description", c0Var.e());
        contentValues.put("geolocation", p10);
        contentValues.put("radius", c0Var.k());
        contentValues.put("datetime", c0Var.f());
        contentValues.put("actionname", c0Var.d());
        long insert = writableDatabase.insert("proximityAlerts", null, contentValues);
        writableDatabase.close();
        return insert;
    }

    public void b() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.delete("proximityAlerts", null, null);
        writableDatabase.close();
    }

    public d0 c() {
        d0 d0Var = new d0();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Cursor rawQuery = writableDatabase.rawQuery("SELECT  * FROM proximityAlerts", null);
        while (rawQuery.moveToNext()) {
            try {
                c0 c0Var = new c0();
                c0Var.o(Integer.valueOf(rawQuery.getInt(rawQuery.getColumnIndexOrThrow("id"))));
                c0Var.q(rawQuery.getString(rawQuery.getColumnIndexOrThrow(AppMeasurementSdk.ConditionalUserProperty.NAME)));
                c0Var.m(rawQuery.getString(rawQuery.getColumnIndexOrThrow("description")));
                c0Var.p(rawQuery.getString(rawQuery.getColumnIndexOrThrow("geolocation")));
                c0Var.r(Integer.valueOf(rawQuery.getInt(rawQuery.getColumnIndexOrThrow("radius"))));
                c0Var.n(rawQuery.getString(rawQuery.getColumnIndexOrThrow("datetime")));
                c0Var.l(rawQuery.getString(rawQuery.getColumnIndexOrThrow("actionname")));
                d0Var.add(c0Var);
            } catch (IllegalArgumentException e10) {
                g0.f34465j.w(e10);
            }
        }
        writableDatabase.close();
        return d0Var;
    }

    public c0 d(int i10) {
        g0.f34465j.b("SELECT  * FROM proximityAlerts WHERE id = ?");
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Cursor rawQuery = writableDatabase.rawQuery("SELECT  * FROM proximityAlerts WHERE id = ?", new String[]{String.valueOf(i10)});
        g0.f34465j.b("cursor count :" + rawQuery.getCount());
        c0 c0Var = null;
        while (rawQuery.moveToNext()) {
            try {
                c0 c0Var2 = new c0();
                try {
                    c0Var2.o(Integer.valueOf(rawQuery.getInt(rawQuery.getColumnIndexOrThrow("id"))));
                    c0Var2.q(rawQuery.getString(rawQuery.getColumnIndexOrThrow(AppMeasurementSdk.ConditionalUserProperty.NAME)));
                    c0Var2.m(rawQuery.getString(rawQuery.getColumnIndexOrThrow("description")));
                    c0Var2.p(rawQuery.getString(rawQuery.getColumnIndexOrThrow("geolocation")));
                    c0Var2.r(Integer.valueOf(rawQuery.getInt(rawQuery.getColumnIndexOrThrow("radius"))));
                    c0Var2.n(rawQuery.getString(rawQuery.getColumnIndexOrThrow("datetime")));
                    c0Var2.l(rawQuery.getString(rawQuery.getColumnIndexOrThrow("actionname")));
                    c0Var = c0Var2;
                } catch (IllegalArgumentException e10) {
                    e = e10;
                    c0Var = c0Var2;
                    g0.f34465j.w(e);
                    writableDatabase.close();
                    g0.f34465j.b("return" + c0Var);
                    return c0Var;
                }
            } catch (IllegalArgumentException e11) {
                e = e11;
            }
        }
        writableDatabase.close();
        g0.f34465j.b("return" + c0Var);
        return c0Var;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE proximityAlerts(id INTEGER PRIMARY KEY,name TEXT,description TEXT,geolocation TEXT,radius INTEGER,datetime TEXT,actionname TEXT)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS proximityAlerts");
        onCreate(sQLiteDatabase);
    }
}
