package e3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import b3.EnumC0438c;
import g3.InterfaceC0754b;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements InterfaceC0754b, f3.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f11556a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11557b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11558c;

    public /* synthetic */ h(Object obj, long j9, Object obj2) {
        this.f11557b = obj;
        this.f11558c = obj2;
        this.f11556a = j9;
    }

    @Override // f3.f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i9 = ((EnumC0438c) this.f11558c).f9407a;
        String num = Integer.toString(i9);
        String str = (String) this.f11557b;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, num});
        try {
            boolean z8 = rawQuery.getCount() > 0;
            rawQuery.close();
            long j9 = this.f11556a;
            if (z8) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j9 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i9)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i9));
            contentValues.put("events_dropped_count", Long.valueOf(j9));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // g3.InterfaceC0754b
    public Object c() {
        i iVar = (i) this.f11557b;
        long d4 = iVar.f11565g.d() + this.f11556a;
        f3.h hVar = (f3.h) iVar.f11561c;
        Y2.i iVar2 = (Y2.i) this.f11558c;
        hVar.getClass();
        hVar.c(new f3.e(d4, iVar2));
        return null;
    }
}
