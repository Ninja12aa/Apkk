package t5;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.location.Location;
import i4.e0;
import i4.f0;
import org.json.JSONException;
import org.json.JSONObject;
import u3.g0;

/* loaded from: classes.dex */
public class b extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    private static b f34244a;

    private b(Context context) {
        super(context, "trackingLocationsManager", (SQLiteDatabase.CursorFactory) null, 1);
    }

    public static synchronized b d(Context context) {
        b bVar;
        synchronized (b.class) {
            try {
                if (f34244a == null) {
                    f34244a = new b(context);
                }
                bVar = f34244a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public long a(Location location) {
        e0 b10 = e0.f29265a.b(location);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("datetime", Long.valueOf(b10.getTime() / 1000));
        contentValues.put("geolocation", b10.d().toString());
        return writableDatabase.insert("trackingLocation", null, contentValues);
    }

    public void b() {
        getWritableDatabase().delete("trackingLocation", null, null);
    }

    public f0 c() {
        f0 f0Var = new f0();
        Cursor rawQuery = getWritableDatabase().rawQuery("SELECT  * FROM trackingLocation", null);
        while (rawQuery.moveToNext()) {
            try {
                f0Var.add(e0.f29265a.a(new JSONObject(rawQuery.getString(rawQuery.getColumnIndexOrThrow("geolocation"))), Integer.valueOf(rawQuery.getColumnIndexOrThrow("id")), Long.valueOf(rawQuery.getLong(rawQuery.getColumnIndexOrThrow("datetime")) * 1000)));
            } catch (IllegalArgumentException | JSONException e10) {
                g0.f34465j.w(e10);
            }
        }
        return f0Var;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE trackingLocation(id INTEGER PRIMARY KEY,datetime INTEGER,geolocation TEXT)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS trackingLocation");
        onCreate(sQLiteDatabase);
    }
}
