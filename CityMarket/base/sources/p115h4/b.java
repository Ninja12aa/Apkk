package p115h4;

import B2.c;
import J2.a;
import android.content.ContentValues;
import android.database.Cursor;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: compiled from: DisplayedIamRepository.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends C2.b<a> {
    public b(c cVar, a aVar) {
        super("displayed_iam", cVar, aVar);
    }

    @Override // C2.b
    public final ContentValues d(a aVar) {
        a aVar2 = aVar;
        ContentValues contentValues = new ContentValues();
        contentValues.put("campaign_id", aVar2.f28650a);
        contentValues.put(Constants.TIMESTAMP, Long.valueOf(aVar2.f28651b));
        return contentValues;
    }

    @Override // C2.b
    public final a e(Cursor cursor) {
        return new a(cursor.getString(cursor.getColumnIndexOrThrow("campaign_id")), cursor.getLong(cursor.getColumnIndexOrThrow(Constants.TIMESTAMP)));
    }
}
