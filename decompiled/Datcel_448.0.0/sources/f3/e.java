package f3;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import i3.AbstractC0810a;
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f11952a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y2.i f11953b;

    public /* synthetic */ e(long j9, Y2.i iVar) {
        this.f11952a = j9;
        this.f11953b = iVar;
    }

    @Override // f3.f
    public final Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f11952a));
        Y2.i iVar = this.f11953b;
        String str = iVar.f7864a;
        V2.d dVar = iVar.f7866c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC0810a.a(dVar))}) < 1) {
            contentValues.put("backend_name", iVar.f7864a);
            contentValues.put(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, Integer.valueOf(AbstractC0810a.a(dVar)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }
}
