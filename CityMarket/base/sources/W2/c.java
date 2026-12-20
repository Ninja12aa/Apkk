package W2;

import android.content.ContentValues;
import android.database.Cursor;
import com.emarsys.core.request.model.RequestMethod;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RequestModelRepository.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends C2.b<b> {
    public c(B2.c cVar, J2.a aVar) {
        super("request", cVar, aVar);
    }

    @Override // C2.b
    public final ContentValues d(b bVar) {
        b bVar2 = bVar;
        ContentValues contentValues = new ContentValues();
        contentValues.put("request_id", bVar2.f8817f);
        contentValues.put(Constants.METHOD, bVar2.f8812a.name());
        contentValues.put("url", bVar2.f8818g.toString());
        contentValues.put("headers", p130i3.b.b(bVar2.f8814c));
        contentValues.put("payload", p130i3.b.b(bVar2.f8813b));
        contentValues.put(Constants.TIMESTAMP, Long.valueOf(bVar2.f8815d));
        contentValues.put("ttl", Long.valueOf(bVar2.f8816e));
        return contentValues;
    }

    @Override // C2.b
    public final b e(Cursor cursor) {
        Map map;
        Map map2;
        String string = cursor.getString(cursor.getColumnIndexOrThrow("request_id"));
        RequestMethod requestMethodValueOf = RequestMethod.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(Constants.METHOD)));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("url"));
        try {
            map = (Map) p130i3.b.a(cursor.getBlob(cursor.getColumnIndexOrThrow("headers")));
        } catch (p130i3.a | ClassCastException unused) {
            map = new HashMap();
        }
        try {
            map2 = (Map) p130i3.b.a(cursor.getBlob(cursor.getColumnIndexOrThrow("payload")));
        } catch (p130i3.a | ClassCastException unused2) {
            map2 = new HashMap();
        }
        return new b(string2, requestMethodValueOf, map2, map, cursor.getLong(cursor.getColumnIndexOrThrow(Constants.TIMESTAMP)), cursor.getLong(cursor.getColumnIndexOrThrow("ttl")), string);
    }
}
